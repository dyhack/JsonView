package cy.jsonview.listener;

import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;
import javax.swing.JTree;
import java.util.HashMap;
import java.util.Map;

public class TreeNodeMenuItemActionListenerTest {

    private JTree tree;
    private Map jsonEleTreeMap;

    @Before
    public void setUp() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("o-JSON");
        tree = new JTree(root);
        jsonEleTreeMap = new HashMap();
    }

    @Test
    public void testConstructor() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("v-key : \"value\"");
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 1, node, jsonEleTreeMap);
        assertNotNull(listener);
    }

    @Test
    public void testCopyTreeNodePath() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("o-root");
        DefaultMutableTreeNode child = new DefaultMutableTreeNode("v-name : \"John\"");
        root.add(child);

        TreePath path = new TreePath(new Object[]{root, child});
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 4, path, jsonEleTreeMap);

        String result = listener.copyTreeNodePath(path);
        assertNotNull(result);
    }

    @Test
    public void testCopyTreeNodePathWithArrayIndex() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("o-root");
        DefaultMutableTreeNode arrayNode = new DefaultMutableTreeNode("a-items");
        DefaultMutableTreeNode itemNode = new DefaultMutableTreeNode("v-[0] : \"value\"");
        root.add(arrayNode);
        arrayNode.add(itemNode);

        TreePath path = new TreePath(new Object[]{root, arrayNode, itemNode});
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 4, path, jsonEleTreeMap);

        String result = listener.copyTreeNodePath(path);
        assertNotNull(result);
    }

    @Test
    public void testCopySimilarPathKeyValue() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("o-root");
        DefaultMutableTreeNode parent = new DefaultMutableTreeNode("o-parent");
        DefaultMutableTreeNode child = new DefaultMutableTreeNode("v-key : \"value\"");

        root.add(parent);
        parent.add(child);

        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 5, child, jsonEleTreeMap);

        String result = listener.copySimilarPathKeyValue(child);
        assertNotNull(result);
    }

    @Test
    public void testCopySimilarPathKeyValueWithNullParent() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("v-key : \"value\"");

        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 5, node, jsonEleTreeMap);

        String result = listener.copySimilarPathKeyValue(node);
        assertEquals("", result);
    }

    @Test
    public void testCopySimilarPathKeyValueWithGrandparentNull() {
        DefaultMutableTreeNode parent = new DefaultMutableTreeNode("o-parent");
        DefaultMutableTreeNode child = new DefaultMutableTreeNode("v-key : \"value\"");
        parent.add(child);

        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 5, child, jsonEleTreeMap);

        String result = listener.copySimilarPathKeyValue(child);
        assertEquals("", result);
    }

    @Test
    public void testActionPerformedWithNullObj() {
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 1, null, jsonEleTreeMap);

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
            fail("Should not throw exception with null obj");
        }
    }

    @Test
    public void testCopyNodeContentWithEmptyPath() {
        DefaultMutableTreeNode root = new DefaultMutableTreeNode("o-root");
        DefaultMutableTreeNode child = new DefaultMutableTreeNode("v-name : \"John\"");
        root.add(child);

        TreePath path = new TreePath(new Object[]{root, child});
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 6, path, jsonEleTreeMap);

        jsonEleTreeMap.put(tree.hashCode(), new HashMap());

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
        }
    }

    @Test
    public void testOptType1CopyKey() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("v-name : \"John\"");
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 1, node, jsonEleTreeMap);

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
        }
    }

    @Test
    public void testOptType2CopyValue() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("v-name : \"John\"");
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 2, node, jsonEleTreeMap);

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
        }
    }

    @Test
    public void testOptType3CopyKeyValue() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("v-name : \"John\"");
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 3, node, jsonEleTreeMap);

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
        }
    }

    @Test
    public void testOptType8CopyMapStyle() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("v-name : \"John\"");
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 8, node, jsonEleTreeMap);

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
        }
    }

    @Test
    public void testWithNullValue() {
        DefaultMutableTreeNode node = new DefaultMutableTreeNode("k-key : <null>");
        TreeNodeMenuItemActionListener listener = new TreeNodeMenuItemActionListener(
            tree, 2, node, jsonEleTreeMap);

        try {
            listener.actionPerformed(null);
        } catch (Exception e) {
        }
    }
}
