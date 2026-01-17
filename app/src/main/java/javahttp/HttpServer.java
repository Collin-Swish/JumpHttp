package javahttp;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.InetAddress;
import java.net.UnknownHostException;

public class HttpServer {
    private TreeNode rootNode;
    int port;
    InetAddress address;
    ServerSocket socket;

    public void addHandler(String path, RequestHandler handler) {
        String[] sections = path.split("/");
    }
}
