package cy.jsonview.code;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Map;
import javax.swing.tree.DefaultMutableTreeNode;
import org.xml.sax.SAXException;
import java.io.IOException;
import javax.xml.parsers.ParserConfigurationException;

public class KitTest {

    @Test
    public void testNullNodeWithString() {
        DefaultMutableTreeNode node = Kit.nullNode("testKey");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should start with null prefix", nodeStr.startsWith(Kit.sNull));
        assertTrue("Node should contain key", nodeStr.contains("testKey"));
        assertTrue("Node should contain null marker", nodeStr.contains("<null>"));
    }

    @Test
    public void testNullNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.nullNode(5);
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain index", nodeStr.contains("[5]"));
    }

    @Test
    public void testNumNodeWithString() {
        DefaultMutableTreeNode node = Kit.numNode("price", "100.50");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should start with number prefix", nodeStr.startsWith(Kit.sNum));
        assertTrue("Node should contain key", nodeStr.contains("price"));
        assertTrue("Node should contain value", nodeStr.contains("100.50"));
    }

    @Test
    public void testNumNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.numNode(0, "42");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain index", nodeStr.contains("[0]"));
        assertTrue("Node should contain value", nodeStr.contains("42"));
    }

    @Test
    public void testBoolNodeWithStringTrue() {
        DefaultMutableTreeNode node = Kit.boolNode("active", true);
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should start with boolean prefix", nodeStr.startsWith(Kit.sBool));
        assertTrue("Node should contain key", nodeStr.contains("active"));
        assertTrue("Node should contain true", nodeStr.contains("true"));
    }

    @Test
    public void testBoolNodeWithStringFalse() {
        DefaultMutableTreeNode node = Kit.boolNode("deleted", false);
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain false", nodeStr.contains("false"));
    }

    @Test
    public void testBoolNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.boolNode(3, true);
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain index", nodeStr.contains("[3]"));
    }

    @Test
    public void testStrNodeWithString() {
        DefaultMutableTreeNode node = Kit.strNode("name", "John");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should start with string prefix", nodeStr.startsWith(Kit.sStr));
        assertTrue("Node should contain key", nodeStr.contains("name"));
        assertTrue("Node should contain quoted value", nodeStr.contains("\"John\""));
    }

    @Test
    public void testStrNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.strNode(2, "test");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain index", nodeStr.contains("[2]"));
    }

    @Test
    public void testObjNodeWithString() {
        DefaultMutableTreeNode node = Kit.objNode("user");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertEquals("Node string should match", Kit.sObj + "user", nodeStr);
    }

    @Test
    public void testObjNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.objNode(1);
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain index", nodeStr.contains("[1]"));
    }

    @Test
    public void testArrNodeWithString() {
        DefaultMutableTreeNode node = Kit.arrNode("items");
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertEquals("Node string should match", Kit.sArr + "items", nodeStr);
    }

    @Test
    public void testArrNodeWithIndex() {
        DefaultMutableTreeNode node = Kit.arrNode(0);
        assertNotNull("Node should not be null", node);
        String nodeStr = node.toString();
        assertTrue("Node should contain index", nodeStr.contains("[0]"));
    }

    @Test
    public void testTreeNode() {
        DefaultMutableTreeNode node = Kit.treeNode("testNode");
        assertNotNull("Node should not be null", node);
        assertEquals("Node string should match", "testNode", node.toString());
    }

    @Test
    public void testFkey() {
        String result = Kit.fkey(10);
        assertEquals("Should return bracketed index", "[10]", result);
    }

    @Test
    public void testFArrKey() {
        String result = Kit.fArrKey(5);
        assertTrue("Should start with array prefix", result.startsWith(Kit.sArr));
        assertTrue("Should contain bracketed index", result.contains("[5]"));
    }

    @Test
    public void testGetIndexValid() {
        int index = Kit.getIndex("test[42]");
        assertEquals("Should extract index 42", 42, index);
    }

    @Test
    public void testGetIndexInvalid() {
        int index = Kit.getIndex("testNoIndex");
        assertEquals("Should return -1 for no index", -1, index);
    }

    @Test
    public void testGetIndexNull() {
        int index = Kit.getIndex(null);
        assertEquals("Should return -1 for null", -1, index);
    }

    @Test
    public void testGetIndexEmpty() {
        int index = Kit.getIndex("");
        assertEquals("Should return -1 for empty string", -1, index);
    }

    @Test
    public void testGetKey() {
        String key = Kit.getKey("testKey[5]");
        assertEquals("Should extract key", "testKey", key);
    }

    @Test
    public void testGetKeyNoIndex() {
        String key = Kit.getKey("simpleKey");
        assertEquals("Should return original string", "simpleKey", key);
    }

    @Test
    public void testPstrArray() {
        String[] result = Kit.pstr("a-items");
        assertEquals("Type should be 'a'", Kit.cArr, result[0]);
        assertEquals("Key should be 'items'", "items", result[1]);
        assertEquals("Value should be 'Array'", Kit.array, result[2]);
    }

    @Test
    public void testPstrObject() {
        String[] result = Kit.pstr("o-user");
        assertEquals("Type should be 'o'", Kit.cObj, result[0]);
        assertEquals("Key should be 'user'", "user", result[1]);
        assertEquals("Value should be 'Object'", Kit.object, result[2]);
    }

    @Test
    public void testPstrString() {
        String[] result = Kit.pstr("v-name : \"John\"");
        assertEquals("Type should be 'v'", Kit.cStr, result[0]);
        assertEquals("Key should be 'name'", "name", result[1]);
        assertEquals("Value should be 'John'", "John", result[2]);
    }

    @Test
    public void testPstrNumber() {
        String[] result = Kit.pstr("n-age : 25");
        assertEquals("Type should be 'n'", Kit.cNum, result[0]);
        assertEquals("Key should be 'age'", "age", result[1]);
        assertEquals("Value should be '25'", "25", result[2]);
    }

    @Test
    public void testPstrBoolean() {
        String[] result = Kit.pstr("b-active : true");
        assertEquals("Type should be 'b'", Kit.cBool, result[0]);
        assertEquals("Key should be 'active'", "active", result[1]);
        assertEquals("Value should be 'true'", "true", result[2]);
    }

    @Test
    public void testXmlToMapSimple() throws SAXException, IOException, ParserConfigurationException {
        String xml = "<?xml version=\"1.0\" encoding=\"UTF-8\"?><root><name>test</name></root>";
        Map<String, Object> result = Kit.xmlToMap(xml);
        assertNotNull("Result should not be null", result);
        assertTrue("Result should contain root key", result.containsKey("root"));
    }

    @Test
    public void testMapStringToJsonStringSimple() {
        String mapStr = "{name=John, age=30}";
        String result = Kit.mapStringToJsonString(mapStr);
        assertTrue("Result should contain name key", result.contains("\"name\""));
        assertTrue("Result should contain John value", result.contains("\"John\""));
        assertTrue("Result should contain age key", result.contains("\"age\""));
        assertTrue("Result should contain 30 value", result.contains("\"30\""));
    }

    @Test
    public void testMapStringToJsonStringNested() {
        String mapStr = "{user={name=John}}";
        String result = Kit.mapStringToJsonString(mapStr);
        assertTrue("Result should be valid JSON structure", result.contains("{") && result.contains("}"));
    }

    @Test
    public void testMapStringToJsonStringArray() {
        String mapStr = "{items=[a, b, c]}";
        String result = Kit.mapStringToJsonString(mapStr);
        assertTrue("Result should contain array brackets", result.contains("[") && result.contains("]"));
    }

    @Test
    public void testFormatXMLPrettyPrint() throws Exception {
        String xml = "<root><child>value</child></root>";
        String result = Kit.formatXML(xml, true);
        assertNotNull("Result should not be null", result);
        assertTrue("Result should contain root element", result.contains("root"));
        assertTrue("Result should contain child element", result.contains("child"));
    }

    @Test
    public void testFormatXMLCompact() throws Exception {
        String xml = "<root><child>value</child></root>";
        String result = Kit.formatXML(xml, false);
        assertNotNull("Result should not be null", result);
        assertTrue("Result should contain root element", result.contains("root"));
    }

    @Test
    public void testConstants() {
        assertEquals("Split constant", " : ", Kit.split);
        assertEquals("Sign constant", "-", Kit.sign);
        assertEquals("Null type constant", "k", Kit.cNull);
        assertEquals("Number type constant", "n", Kit.cNum);
        assertEquals("Object type constant", "o", Kit.cObj);
        assertEquals("Array type constant", "a", Kit.cArr);
        assertEquals("String type constant", "v", Kit.cStr);
        assertEquals("Boolean type constant", "b", Kit.cBool);
    }
}
