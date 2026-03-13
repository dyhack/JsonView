package cy.jsonview.code;

import com.alibaba.fastjson.JSONObject;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class JsonLHandlerTest {
    
    private JsonLHandler handler;
    private File testFile;
    private File tempDir;
    
    @Before
    public void setUp() throws IOException {
        handler = new JsonLHandler(StandardCharsets.UTF_8);
        tempDir = new File("temp_test");
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }
        testFile = new File(tempDir, "test.jsonl");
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
    public void testWriteAndRead() throws JsonLException, IOException {
        List<Object> dataList = new ArrayList<>();
        JSONObject obj1 = new JSONObject();
        obj1.put("name", "张三");
        obj1.put("age", 25);
        dataList.add(obj1);
        
        JSONObject obj2 = new JSONObject();
        obj2.put("name", "李四");
        obj2.put("age", 30);
        dataList.add(obj2);
        
        handler.writeToFile(testFile, dataList);
        
        List<Object> result = handler.readFromFile(testFile);
        
        assertEquals(2, result.size());
        assertEquals("张三", ((JSONObject) result.get(0)).getString("name"));
        assertEquals(25, ((JSONObject) result.get(0)).getIntValue("age"));
        assertEquals("李四", ((JSONObject) result.get(1)).getString("name"));
        assertEquals(30, ((JSONObject) result.get(1)).getIntValue("age"));
    }
    
    @Test
    public void testReadFromString() throws JsonLException {
        String jsonlContent = "{\"name\":\"张三\",\"age\":25}\n{\"name\":\"李四\",\"age\":30}";
        
        List<Object> result = handler.readFromString(jsonlContent);
        
        assertEquals(2, result.size());
        assertEquals("张三", ((JSONObject) result.get(0)).getString("name"));
        assertEquals("李四", ((JSONObject) result.get(1)).getString("name"));
    }
    
    @Test
    public void testWriteToString() throws JsonLException {
        List<Object> dataList = new ArrayList<>();
        JSONObject obj = new JSONObject();
        obj.put("name", "测试");
        dataList.add(obj);
        
        String result = handler.writeToString(dataList);
        
        assertTrue(result.contains("\"name\":\"测试\""));
    }
    
    @Test
    public void testReadWithEmptyLines() throws IOException, JsonLException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\"}\n\n\n{\"name\":\"李四\"}\n");
        writer.close();
        
        List<Object> result = handler.readFromFile(testFile);
        
        assertEquals(2, result.size());
    }
    
    @Test(expected = JsonLException.class)
    public void testReadInvalidJson() throws IOException, JsonLException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\"}\n{invalid json}\n");
        writer.close();
        
        handler.readFromFile(testFile);
    }
    
    @Test
    public void testAppendToFile() throws JsonLException, IOException {
        JSONObject obj1 = new JSONObject();
        obj1.put("name", "张三");
        List<Object> dataList = new ArrayList<>();
        dataList.add(obj1);
        handler.writeToFile(testFile, dataList);
        
        JSONObject obj2 = new JSONObject();
        obj2.put("name", "李四");
        handler.appendToFile(testFile, obj2);
        
        List<Object> result = handler.readFromFile(testFile);
        assertEquals(2, result.size());
    }
    
    @Test
    public void testCountLines() throws IOException {
        FileWriter writer = new FileWriter(testFile);
        writer.write("{\"name\":\"张三\"}\n\n\n{\"name\":\"李四\"}\n");
        writer.close();
        
        int count = handler.countLines(testFile);
        assertEquals(2, count);
    }
    
    @Test(expected = JsonLException.class)
    public void testWriteNullList() throws JsonLException, IOException {
        handler.writeToFile(testFile, null);
    }
    
    @Test(expected = JsonLException.class)
    public void testWriteListWithNull() throws JsonLException, IOException {
        List<Object> dataList = new ArrayList<>();
        dataList.add(null);
        handler.writeToFile(testFile, dataList);
    }
}
