package javahttp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;

public class HttpRequest extends HttpHeaderInfo {
    public HashMap<String, String> headers;
    public HashMap<String, String> query;
    public Method method;
    public String path;
    public String relativePath;
    public String version;
    byte[] body;

    private final int MAXBODYSIZE = 30000000;

    public HttpRequest(InputStream reader) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(reader));
        headers = new HashMap<>();
        query = new HashMap<>();
        ArrayList<String> lines = getHeaderLines(input);
        String[] top = lines.removeFirst().split("\\s+");
        method = Method.fromString(top[0]);
        String[] path_parts = top[1].split("[?,&]");
        for(int i = 1; i < path_parts.length; i++) {
            String[] query_parts = path_parts[i].split("=");
            query.put(query_parts[0], query_parts[1]);
        }
        path = path_parts[0];
        relativePath = path;
        version = top[2];
        for(String s : lines) {
            String[] key_value = s.split(": ", 2);
            headers.put(key_value[0], key_value[1]);
        }
        if (headers.containsKey("Content-Length")) {
            int length = Integer.parseInt(headers.get("Content-Length"));
            if (length <= MAXBODYSIZE) {
                body = new byte[length];
            } else {
                body = null;
            }
        } else {
            body = null;
        }
    }
    private ArrayList<String> getHeaderLines(BufferedReader reader) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        String line = "";
        char current = (char) reader.read();
        while (true) {
            while (current != '\r') {
                line += current;
                current = (char) reader.read();
            }
            reader.skip(1);
            if (line.length() == 0) break;
            current = (char) reader.read();
            lines.add(line);
            line = "";
        }
        return lines;
    }
}
