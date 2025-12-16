package javahttp;

import java.io.IOException;
import java.io.OutputStream;

public interface IHttpResponse {
    public void writeResponse(OutputStream writer) throws IOException;
}
