package javahttp;

public class LeafNode implements TreeNode {
    private RequestHandler handler;
    @Override
    public HttpResponse handleRequest(HttpRequest request, String[] sections, int index) {
        StringBuilder relative = new StringBuilder();
        for (int i = index + 1; i < sections.length; i++) {
            relative.append("/").append(sections[i]);
        }
        request.relativePath = relative.toString();
        if (request.relativePath.isEmpty()) {
            request.relativePath = "/";
        }
        return handler.handleRequest(request);
    }
}
