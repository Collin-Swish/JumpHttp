package javahttp;

public enum Method {
    GET,
    POST,
    PUT,
    PATCH,
    DELETE;

    public static Method fromString(String s) {
        switch (s) {
            case "GET":
                return Method.GET;
            case "POST":
                return Method.POST;
            case "PUT":
                return Method.PUT;
            case "PATCH":
                return Method.PATCH;
            case "DELETE":
                return Method.DELETE;
            default:
                throw new IllegalArgumentException("Invalid method");
        }
    }
}
