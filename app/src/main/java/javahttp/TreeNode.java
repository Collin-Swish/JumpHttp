package javahttp;

public interface TreeNode {
    HttpResponse handleRequest(HttpRequest request, String[] sections, int index);
    void addHandler(RequestHandler handler, String[] sections, int index);
}
