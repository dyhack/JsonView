package cy.jsonview.code;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import static org.junit.Assert.*;

public class JsonLValidatorTest {
    
    private JsonLValidator validator;
    private File testFile;
    private File tempDir;
    
    @Before
    public void setUp() throws IOException {
        validator = new JsonLValidator();
        tempDir = new File("temp_test");
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }
        testFile = new File(tempDir, "test_validate.jsonl");
    }
    
    @After
    public void tearDown() {
        if (testFile != null && testFile.exists()) {
            testFile.delete();
        }
        if (tempDir != null && tempDir.exists()) {
            tempDir.delete();
        }
    }
    
    @Test
    public void testValidateValidFile() throws IOException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\",\"age\":25}\n");
        writer.write("{\"name\":\"李四\",\"age\":30}\n");
        writer.close();
        
        JsonLValidator.ValidationResult result = validator.validateFile(testFile);
        
        assertTrue(result.isValid());
        assertEquals(2, result.getTotalLines());
        assertEquals(2, result.getValidLines());
        assertEquals(0, result.getErrors().size());
    }
    
    @Test
    public void testValidateInvalidFile() throws IOException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\"}\n");
        writer.write("{invalid json}\n");
        writer.write("{\"name\":\"李四\"}\n");
        writer.close();
        
        JsonLValidator.ValidationResult result = validator.validateFile(testFile);
        
        assertFalse(result.isValid());
        assertEquals(3, result.getTotalLines());
        assertEquals(2, result.getValidLines());
        assertEquals(1, result.getErrors().size());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }
    
    @Test
    public void testValidateString() {
        String jsonlContent = "{\"name\":\"张三\"}\n{\"name\":\"李四\"}";
        
        JsonLValidator.ValidationResult result = validator.validateString(jsonlContent);
        
        assertTrue(result.isValid());
        assertEquals(2, result.getTotalLines());
        assertEquals(2, result.getValidLines());
    }
    
    @Test
    public void testValidateStringWithErrors() {
        String jsonlContent = "{\"name\":\"张三\"}\n{invalid}\n{\"name\":\"李四\"}";
        
        JsonLValidator.ValidationResult result = validator.validateString(jsonlContent);
        
        assertFalse(result.isValid());
        assertEquals(1, result.getErrors().size());
    }
    
    @Test
    public void testIsValidJsonLFile() throws IOException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\"}\n");
        writer.close();
        
        assertTrue(JsonLValidator.isValidJsonLFile(testFile));
    }
    
    @Test
    public void testIsValidJsonLString() {
        String validJsonl = "{\"name\":\"张三\"}\n{\"name\":\"李四\"}";
        String invalidJsonl = "{\"name\":\"张三\"}\n{invalid}";
        
        assertTrue(JsonLValidator.isValidJsonLString(validJsonl));
        assertFalse(JsonLValidator.isValidJsonLString(invalidJsonl));
    }
    
    @Test
    public void testIsValidJsonLine() {
        assertTrue(JsonLValidator.isValidJsonLine("{\"name\":\"张三\"}"));
        assertFalse(JsonLValidator.isValidJsonLine("{invalid}"));
        assertFalse(JsonLValidator.isValidJsonLine(""));
        assertFalse(JsonLValidator.isValidJsonLine(null));
    }
    
    @Test
    public void testMaxErrorCount() throws IOException {
        validator.setMaxErrorCount(2);
        
        FileWriter writer = new FileWriter(testFile);
        writer.write("{error1}\n{error2}\n{error3}\n{error4}\n");
        writer.close();
        
        JsonLValidator.ValidationResult result = validator.validateFile(testFile);
        
        assertEquals(2, result.getErrors().size());
    }
    
    @Test
    public void testValidationResultSummary() throws IOException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\"}\n{invalid}\n");
        writer.close();
        
        JsonLValidator.ValidationResult result = validator.validateFile(testFile);
        String summary = result.getSummary();
        
        assertNotNull(summary);
        assertTrue(summary.contains("验证结果: 失败"));
        assertTrue(summary.contains("总行数: 2"));
        assertTrue(summary.contains("有效行数: 1"));
    }
}
