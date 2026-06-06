package javahttp;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;

public class HttpResponse extends HttpHeaderInfo implements IHttpResponse {
    public HashMap<String, String> headers;
    public StatusCode statusCode;
    private byte[] _body;
    public HttpResponse() {
        headers = new HashMap<>();
        _body = null;
    }
    public HttpResponse(HashMap<String, String> headers, StatusCode status) {
        this.headers = headers;
        this.statusCode = status;
    }
    public HttpResponse(StatusCode status) {
        this.headers = new HashMap<>();
        statusCode = status;
    }
    public void setBody(byte[] body) {
        _body = body;
        headers.put("Content-Length", Integer.toString(body.length));
    }
    public byte[] getBody() {
        return _body;
    }
    public void writeResponse(OutputStream writer) throws IOException {
        if (!headers.containsKey("Server")) {
            headers.put("Server", "JUMP pre-1.0");
        }
        String status_line = String.format("%s %d %s\r\n", "HTTP/1.1", statusCode.getStatus(), statusCode.getMessage());
        writer.write(status_line.getBytes());
        for(String key : headers.keySet()) {
            writer.write(String.format("%s: %s\r\n", key, headers.get(key)).getBytes());
        }
        writer.write("\r\n".getBytes());
        if (_body == null) {
            return;
        }
        writer.write(_body);
    }
    public static HttpResponse NotFound = new HttpResponse(new HashMap<>(), StatusCode.NotFound);
}
  