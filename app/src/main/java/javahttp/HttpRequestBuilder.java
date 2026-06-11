package javahttp;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

public class HttpRequestBuilder {
    String headline;
    HashMap<String, String> headers;
    HttpParseState state;
    TransferEncoding encoding;
    byte[] body;
    public HttpRequestBuilder() {
        headers = new HashMap<>();
        state = HttpParseState.HeadLine;
        headline = "";
    }
    public HttpRequest readRequest(SocketChannel socket, ByteBuffer buffer) throws IOException {
        int n = socket.read(buffer);
        if (n < 0) {
            return null;
        }
        buffer.flip();
        switch (state) { // A rare case where fallthrough is actually desired. 
            case HeadLine:
                headline = getLine(buffer);
                if (headline.length() == 0) break;
                state = HttpParseState.Headers;
            case Headers:
                getHeaders(buffer);
                if (state == HttpParseState.Body) {
                    
                }
            case Body:
            default:
                break;
        };
        buffer.compact();
        return null;
    }
    private String getLine(ByteBuffer buffer) {
        int start = buffer.position();
        buffer.flip();
        int end = start;
        while (end < buffer.limit() && buffer.get(end) != '\r') {
            end++;
        }
        if (end == buffer.limit()) {
            return "";
        }
        if (end == start) {
            state = HttpParseState.Body;
            return "";
        }
        byte[] bytes = new byte[end - start];
        buffer.get(bytes);
        buffer.position(buffer.position()+2); // discard the \r\n bytes.
        return new String(bytes, StandardCharsets.UTF_8);
    }
    private void getHeaders(ByteBuffer buffer) {
        String line = getLine(buffer);
        while (line.length() != 0) {
            String[] key_value = line.split(": ", 2);
            headers.put(key_value[0], key_value[1]);
            line = getLine(buffer);
        }
    }
}
