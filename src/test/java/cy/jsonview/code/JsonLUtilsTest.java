package cy.jsonview.code;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class JsonLUtilsTest {

    private File tempFile;

    @Before
    public void setUp() throws Exception {
        tempFile = File.createTempFile("jsonl-test-", ".jsonl");
    }

    @After
    public void tearDown() throws Exception {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    public void testReadAndWriteJsonL() throws Exception {
        List<Object> dataList = new ArrayList<>();
        JSONObject obj1 = new JSONObject();
        obj1.put("name", "test1");
        obj1.put("value", 123);
        dataList.add(obj1);

        JSONObject obj2 = new JSONObject();
        obj2.put("name", "test2");
        obj2.put("active", true);
        dataList.add(obj2);

        JSONArray arr = new JSONArray();
        arr.add("a");
        arr.add("b");
        dataList.add(arr);

        JsonLUtils.writeJsonL(dataList, tempFile);

        List<Object> result = JsonLUtils.readJsonL(tempFile);
        assertEquals(3, result.size());

        JSONObject result1 = (JSONObject) result.get(0);
        assertEquals("test1", result1.getString("name"));
        assertEquals(123, result1.getIntValue("value"));

        JSONObject result2 = (JSONObject) result.get(1);
        assertEquals("test2", result2.getString("name"));
        assertTrue(result2.getBooleanValue("active"));

        JSONArray result3 = (JSONArray) result.get(2);
        assertEquals(2, result3.size());
        assertEquals("a", result3.getString(0));
    }

    @Test
    public void testToAndFromJsonLString() throws Exception {
        List<Object> dataList = new ArrayList<>();
        JSONObject obj1 = new JSONObject();
        obj1.put("id", 1);
        dataList.add(obj1);

        JSONObject obj2 = new JSONObject();
        obj2.put("id", 2);
        dataList.add(obj2);

        String jsonlStr = JsonLUtils.toJsonLString(dataList);
        String[] lines = jsonlStr.split("\n");
        assertEquals(2, lines.length);

        List<Object> result = JsonLUtils.fromJsonLString(jsonlStr);
        assertEquals(2, result.size());
    }

    @Test
    public void testValidateJsonLStringValid() {
        String validJsonL = "{\"a\":1}\n{\"b\":2}\n[1,2,3]";
        JsonLValidationResult result = JsonLUtils.validateJsonLString(validJsonL);
        assertTrue(result.isValid());
        assertEquals(3, result.getTotalLines());
        assertEquals(3, result.getValidLines());
        assertEquals(0, result.getInvalidLines());
        assertFalse(result.hasErrors());
    }

    @Test
    public void testValidateJsonLStringInvalid() {
        String invalidJsonL = "{\"a\":1}\ninvalid json\n{\"b\":2}";
        JsonLValidationResult result = JsonLUtils.validateJsonLString(invalidJsonL);
        assertFalse(result.isValid());
        assertEquals(3, result.getTotalLines());
        assertEquals(2, result.getValidLines());
        assertEquals(1, result.getInvalidLines());
        assertTrue(result.hasErrors());
        assertEquals(1, result.getErrors().size());
        assertEquals(2, result.getErrors().get(0).getLineNumber());
    }

    @Test
    public void testValidateJsonLWithBlankLines() {
        String jsonlWithBlanks = "{\"a\":1}\n\n{\"b\":2}\n   ";
        JsonLValidationResult result = JsonLUtils.validateJsonLString(jsonlWithBlanks);
        assertTrue(result.isValid());
        assertEquals(4, result.getTotalLines());
        assertEquals(2, result.getValidLines());
    }

    @Test(expected = JsonLException.class)
    public void testFromJsonLStringWithInvalidJson() throws JsonLException {
        String invalid = "{\"a\":1}\nbad json";
        JsonLUtils.fromJsonLString(invalid);
    }

    @Test
    public void testEmptyString() throws JsonLException {
        List<Object> result = JsonLUtils.fromJsonLString("");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testNullString() throws JsonLException {
        List<Object> result = JsonLUtils.fromJsonLString(null);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testWriteAndReadWithDifferentTypes() throws Exception {
        List<Object> dataList = new ArrayList<>();
        dataList.add("string value");
        dataList.add(12345);
        dataList.add(true);
        dataList.add(null);

        JsonLUtils.writeJsonL(dataList, tempFile);
        List<Object> result = JsonLUtils.readJsonL(tempFile);

        assertEquals(4, result.size());
        assertEquals("string value", result.get(0));
        assertEquals(12345, result.get(1));
        assertEquals(true, result.get(2));
        assertNull(result.get(3));
    }
}
