package javahttp;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;

public class FileServer implements IHttpHandler {
    Path basepath;
    HashMap<String, String> base_headers;
    public FileServer(Path _basepath) {
        basepath = _basepath;
    }
    public HttpResponse handleRequest(HttpRequest request) {
        HttpResponse res = new HttpResponse();
        try {
            res.setBody(Files.readAllBytes(basepath.resolve(request.path)));
            res.statusCode = StatusCode.OK;
        } catch (IOException e) {
            System.err.println(e.getMessage());
            HttpResponse prov_res = new HttpResponse();
            prov_res.statusCode = StatusCode.InternalServerError;
            prov_res.headers = base_headers;
            prov_res.version = "HTTP/1.1";
            return prov_res;
        }
        return res;
    }
}
