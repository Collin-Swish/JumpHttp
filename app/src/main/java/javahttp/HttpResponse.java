package javahttp;

import java.io.OutputStream;
import java.util.HashMap;

public abstract class HttpResponse extends HttpHeaderInfo {
    HashMap<String, String> headers;
    String version;
    StatusCode statusCode;
    byte[] body;
    public void writeHeader(OutputStream writer) {
        String status_line = String.format("%s %d %s");
    }
}
  