package javahttp;

public interface IHttpHandler {
    HttpResponse handleRequest(HttpRequest request);
}
