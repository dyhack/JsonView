package cy.jsonview.code;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

import javax.swing.tree.DefaultMutableTreeNode;
import java.util.Map;
import java.util.List;

public class KitTest {

    @Before
    public void setUp() {
    }

    @Test
    public void testNullNodeWithKey() {
        DefaultMutableTreeNode node = Kit.nullNode("testKey");
        assertNotNull(node);
        assertEquals("k-testKey : <null>", node.toString());
    }

    @Test
    public void testNullNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.nullNode(0);
        assertNotNull(node);
        assertEquals("k-[0] : <null>", node.toString());
    }

    @Test
    public void testNumNodeWithKey() {
        DefaultMutableTreeNode node = Kit.numNode("age", "25");
        assertNotNull(node);
        assertEquals("n-age : 25", node.toString());
    }

    @Test
    public void testNumNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.numNode(1, "100");
        assertNotNull(node);
        assertEquals("n-[1] : 100", node.toString());
    }

    @Test
    public void testBoolNodeTrue() {
        DefaultMutableTreeNode node = Kit.boolNode("active", true);
        assertNotNull(node);
        assertEquals("b-active : true", node.toString());
    }

    @Test
    public void testBoolNodeFalse() {
        DefaultMutableTreeNode node = Kit.boolNode("active", false);
        assertNotNull(node);
        assertEquals("b-active : false", node.toString());
    }

    @Test
    public void testBoolNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.boolNode(0, true);
        assertNotNull(node);
        assertEquals("b-[0] : true", node.toString());
    }

    @Test
    public void testStrNodeWithKey() {
        DefaultMutableTreeNode node = Kit.strNode("name", "John");
        assertNotNull(node);
        assertEquals("v-name : \"John\"", node.toString());
    }

    @Test
    public void testStrNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.strNode(0, "value");
        assertNotNull(node);
        assertEquals("v-[0] : \"value\"", node.toString());
    }

    @Test
    public void testObjNodeWithKey() {
        DefaultMutableTreeNode node = Kit.objNode("person");
        assertNotNull(node);
        assertEquals("o-person", node.toString());
    }

    @Test
    public void testObjNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.objNode(0);
        assertNotNull(node);
        assertEquals("o-[0]", node.toString());
    }

    @Test
    public void testArrNodeWithKey() {
        DefaultMutableTreeNode node = Kit.arrNode("items");
        assertNotNull(node);
        assertEquals("a-items", node.toString());
    }

    @Test
    public void testArrNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.arrNode(0);
        assertNotNull(node);
        assertEquals("a-[0]", node.toString());
    }

    @Test
    public void testFkey() {
        assertEquals("[0]", Kit.fkey(0));
        assertEquals("[5]", Kit.fkey(5));
        assertEquals("[100]", Kit.fkey(100));
    }

    @Test
    public void testFArrKey() {
        assertEquals("a-[0]", Kit.fArrKey(0));
        assertEquals("a-[3]", Kit.fArrKey(3));
    }

    @Test
    public void testGetIndex() {
        assertEquals(0, Kit.getIndex("[0]"));
        assertEquals(5, Kit.getIndex("key[5]"));
        assertEquals(100, Kit.getIndex("items[100]"));
        assertEquals(-1, Kit.getIndex("noIndex"));
        assertEquals(-1, Kit.getIndex(""));
        assertEquals(-1, Kit.getIndex(null));
    }

    @Test
    public void testGetKey() {
        assertEquals("key", Kit.getKey("key[5]"));
        assertEquals("items", Kit.getKey("items[100]"));
        assertEquals("noIndex", Kit.getKey("noIndex"));
        assertEquals("", Kit.getKey(""));
    }

    @Test
    public void testPstrWithNull() {
        String[] result = Kit.pstr("k-key : <null>");
        assertEquals(3, result.length);
        assertEquals("k", result[0]);
        assertEquals("key", result[1]);
        assertEquals("<null>", result[2]);
    }

    @Test
    public void testPstrWithNumber() {
        String[] result = Kit.pstr("n-age : 25");
        assertEquals(3, result.length);
        assertEquals("n", result[0]);
        assertEquals("age", result[1]);
        assertEquals("25", result[2]);
    }

    @Test
    public void testPstrWithString() {
        String[] result = Kit.pstr("v-name : \"John\"");
        assertEquals(3, result.length);
        assertEquals("v", result[0]);
        assertEquals("name", result[1]);
        assertEquals("John", result[2]);
    }

    @Test
    public void testPstrWithArray() {
        String[] result = Kit.pstr("a-items");
        assertEquals(3, result.length);
        assertEquals("a", result[0]);
        assertEquals("items", result[1]);
        assertEquals("Array", result[2]);
    }

    @Test
    public void testPstrWithObject() {
        String[] result = Kit.pstr("o-person");
        assertEquals(3, result.length);
        assertEquals("o", result[0]);
        assertEquals("person", result[1]);
        assertEquals("Object", result[2]);
    }

    @Test
    public void testPstrWithBoolean() {
        String[] result = Kit.pstr("b-active : true");
        assertEquals(3, result.length);
        assertEquals("b", result[0]);
        assertEquals("active", result[1]);
        assertEquals("true", result[2]);
    }

    @Test
    public void testMapStringToJsonString() {
        String mapStr = "{name=John, age=25}";
        String json = Kit.mapStringToJsonString(mapStr);
        assertNotNull(json);
        assertTrue(json.contains("\"name\":"));
        assertTrue(json.contains("\"John\""));
        assertTrue(json.contains("\"age\":"));
        assertTrue(json.contains("\"25\""));
    }

    @Test
    public void testMapStringToJsonStringWithNested() {
        String mapStr = "{person={name=John, age=25}}";
        String json = Kit.mapStringToJsonString(mapStr);
        assertNotNull(json);
        assertTrue(json.contains("\"person\":"));
        assertTrue(json.contains("\"name\":"));
        assertTrue(json.contains("\"John\""));
    }

    @Test
    public void testMapStringToJsonStringWithArray() {
        String mapStr = "{items=[a,b,c]}";
        String json = Kit.mapStringToJsonString(mapStr);
        assertNotNull(json);
        assertTrue(json.contains("\"items\":"));
    }

    @Test
    public void testMapStringToJsonStringEmpty() {
        String mapStr = "{}";
        String json = Kit.mapStringToJsonString(mapStr);
        assertNotNull(json);
        assertEquals("{}", json);
    }

    @Test
    public void testXmlToMap() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><root><name>John</name><age>25</age></root>";
        Map result = Kit.xmlToMap(xml);
        assertNotNull(result);
        assertTrue(result.containsKey("root"));
    }

    @Test
    public void testXmlToMapWithNested() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><root><person><name>John</name></person></root>";
        Map result = Kit.xmlToMap(xml);
        assertNotNull(result);
        assertTrue(result.containsKey("root"));
    }

    @Test
    public void testFormatXMLPretty() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><root><name>John</name></root>";
        String formatted = Kit.formatXML(xml, true);
        assertNotNull(formatted);
        assertTrue(formatted.contains("<root>"));
        assertTrue(formatted.contains("<name>"));
        assertTrue(formatted.contains("John"));
    }

    @Test
    public void testFormatXMLCompact() throws Exception {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><root><name>John</name></root>";
        String formatted = Kit.formatXML(xml, false);
        assertNotNull(formatted);
        assertTrue(formatted.contains("<root>"));
        assertTrue(formatted.contains("<name>"));
    }

    @Test
    public void testConstants() {
        assertEquals(" : ", Kit.split);
        assertEquals("-", Kit.sign);
        assertEquals("k", Kit.cNull);
        assertEquals("n", Kit.cNum);
        assertEquals("o", Kit.cObj);
        assertEquals("a", Kit.cArr);
        assertEquals("v", Kit.cStr);
        assertEquals("b", Kit.cBool);
        assertEquals("k-", Kit.sNull);
        assertEquals("n-", Kit.sNum);
        assertEquals("o-", Kit.sObj);
        assertEquals("a-", Kit.sArr);
        assertEquals("v-", Kit.sStr);
        assertEquals("b-", Kit.sBool);
        assertEquals("Array", Kit.array);
        assertEquals("Object", Kit.object);
        assertEquals("\"", Kit.QUOT);
    }
}
