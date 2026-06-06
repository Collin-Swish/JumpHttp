package javahttp;

public class HttpConflictException extends RuntimeException {
    public HttpConflictException() {
        super();
    }

    public HttpConflictException(String message) {
        super(message);
    }

    public HttpConflictException(String message, Throwable cause) {
        super(message, cause);
    }
}
