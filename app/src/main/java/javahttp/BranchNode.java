package javahttp;

import java.util.HashMap;

public class BranchNode implements TreeNode {
    public HashMap<String, TreeNode> children;
    @Override
    public HttpResponse handleRequest(HttpRequest request, String[] sections, int index) {
        if (index == sections.length || !children.containsKey(sections[index])) {
            return HttpResponse.NotFound;
        }
        return children.get(sections[index]).handleRequest(request, sections, index+1);
    }
    @Override
    public void addHandler(RequestHandler handler, String[] sections, int index) {
        TreeNode next_node = children.get(sections[index]);
        TreeNode new_node = NodeFactory.buildNode(handler, sections, index, next_node);
        children.put(sections[index], new_node);
        new_node.addHandler(handler, sections, index+1);
    }
    
}
