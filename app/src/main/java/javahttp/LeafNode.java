package javahttp;

import java.util.HashMap;

public class LeafNode implements TreeNode {
    public HashMap<String, TreeNode> children;
    private RequestHandler handler;
    public LeafNode(RequestHandler handler) {
        this.children = new HashMap<>();
        this.handler = handler;
    }
    @Override
    public HttpResponse handleRequest(HttpRequest request, String[] sections, int index) {
        if (index < sections.length && children.containsKey(sections[index])) {
            return children.get(sections[index]).handleRequest(request, sections, index+1);
        }
        if (sections.length != 0 && sections[index] != "*") {
            return HttpResponse.NotFound;
        }
        StringBuilder relative = new StringBuilder();
        for (int i = index + 1; i < sections.length; i++) {
            relative.append("/").append(sections[i]);
        }
        request.relativePath = relative.toString();
        if (request.relativePath.isEmpty()) {
            request.relativePath = "/";
        }
        if (handler == null) {
            return new HttpResponse(StatusCode.NotFound);
        }
        return handler.handleRequest(request);
    }
    @Override
    public void addHandler(RequestHandler handler, String[] sections, int index) throws HttpConflictException {
        TreeNode next_node = children.get(sections[index]);
        TreeNode new_node = NodeFactory.buildNode(handler, sections, index, next_node);
        children.put(sections[index], new_node);
        if (index+1 < sections.length) {
            new_node.addHandler(handler, sections, index+1);
        }
    }
}