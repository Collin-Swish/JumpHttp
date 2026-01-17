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
    
}
