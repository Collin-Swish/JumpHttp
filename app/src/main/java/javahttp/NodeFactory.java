package javahttp;

import java.util.Map.Entry;

public class NodeFactory {
    public static TreeNode buildNode(RequestHandler handler, String[] sections, int index, TreeNode old_node) throws HttpConflictException {
        // Check if this is the last section in the list;
        if (index+1 >= sections.length) {
            // This node will only be a leaf node. 
            LeafNode node = new LeafNode(handler);
            if (old_node != null) {
                if (old_node instanceof LeafNode) {
                    throw new HttpConflictException("Duplicate path handler at %s".formatted(String.join("/", sections)));
                }
                if (old_node instanceof BranchNode) {
                    BranchNode pnode = (BranchNode)old_node;
                    for (Entry<String, TreeNode> entry : pnode.children.entrySet()) {
                        node.children.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            return node;
        }
        // This is an intermediary node. Check if prev_node exists if not, make it a branch node. 
        if (old_node == null) {
            return new BranchNode();
        }
        return old_node;
    }
}
