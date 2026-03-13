package cy.jsonview.code;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.*;

import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;

public class LogTest {

    private static final String LOG_FILE = "log.txt";

    @Before
    public void setUp() {
        File logFile = new File(LOG_FILE);
        if (logFile.exists()) {
            logFile.delete();
        }
    }

    @After
    public void tearDown() {
        File logFile = new File(LOG_FILE);
        if (logFile.exists()) {
            logFile.delete();
        }
    }

    @Test
    public void testWriteString() throws Exception {
        String testMessage = "Test log message";
        Log.write(testMessage);

        File logFile = new File(LOG_FILE);
        assertTrue("Log file should exist", logFile.exists());

        BufferedReader reader = new BufferedReader(new FileReader(logFile));
        String line = reader.readLine();
        reader.close();

        assertNotNull("Log file should contain content", line);
        assertTrue("Log should contain test message", line.contains(testMessage));
    }

    @Test
    public void testWriteMultipleStrings() throws Exception {
        String message1 = "First message";
        String message2 = "Second message";

        Log.write(message1);
        Log.write(message2);

        File logFile = new File(LOG_FILE);
        assertTrue("Log file should exist", logFile.exists());

        BufferedReader reader = new BufferedReader(new FileReader(logFile));
        String line1 = reader.readLine();
        String line2 = reader.readLine();
        reader.close();

        assertNotNull("First line should exist", line1);
        assertNotNull("Second line should exist", line2);
        assertTrue("First line should contain message1", line1.contains(message1));
        assertTrue("Second line should contain message2", line2.contains(message2));
    }

    @Test
    public void testWriteException() throws Exception {
        Exception testException = new RuntimeException("Test exception message");
        Log.write(testException);

        File logFile = new File(LOG_FILE);
        assertTrue("Log file should exist", logFile.exists());

        BufferedReader reader = new BufferedReader(new FileReader(logFile));
        String line = reader.readLine();
        reader.close();

        assertNotNull("Log file should contain content", line);
        assertTrue("Log should contain exception indicator", line.contains("异常:"));
        assertTrue("Log should contain exception message", line.contains("Test exception message"));
    }

    @Test
    public void testWriteNullPointerException() throws Exception {
        Exception testException = new NullPointerException("Null pointer test");
        Log.write(testException);

        File logFile = new File(LOG_FILE);
        assertTrue("Log file should exist", logFile.exists());

        BufferedReader reader = new BufferedReader(new FileReader(logFile));
        String line = reader.readLine();
        reader.close();

        assertNotNull("Log file should contain content", line);
        assertTrue("Log should contain exception indicator", line.contains("异常:"));
    }

    @Test
    public void testWriteEmptyString() throws Exception {
        Log.write("");

        File logFile = new File(LOG_FILE);
        assertTrue("Log file should exist", logFile.exists());

        BufferedReader reader = new BufferedReader(new FileReader(logFile));
        String line = reader.readLine();
        reader.close();

        assertNotNull("Log file should contain content", line);
    }

    @Test
    public void testWriteSpecialCharacters() throws Exception {
        String specialMessage = "Special chars: äöü 中文 🎉 \\n \\t";
        Log.write(specialMessage);

        File logFile = new File(LOG_FILE);
        assertTrue("Log file should exist", logFile.exists());

        BufferedReader reader = new BufferedReader(new FileReader(logFile));
        String line = reader.readLine();
        reader.close();

        assertNotNull("Log file should contain content", line);
    }
}
