package javahttp;

public class TestHandler implements RequestHandler {
    public TestHandler() {
        count = 0;
    }
    int count;
    @Override
    public HttpResponse handleRequest(HttpRequest request) {
        System.out.println(request.relativePath);
        HttpResponse res = new HttpResponse();
        res.statusCode = StatusCode.OK;
        res.setBody("{\"status\": \"OK\", \"count\": \"%s\"}".formatted(count++).getBytes());
        res.headers.put("Content-Type", "application/json");
        return res;
    }
    
}
