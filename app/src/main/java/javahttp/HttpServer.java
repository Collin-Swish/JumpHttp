package javahttp;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;
import java.net.InetSocketAddress;

public class HttpServer {
    private TreeNode rootNode;
    int port;
    InetAddress address;
    ServerSocket socket;
    int backlogs;
    public HttpServer(String address) throws IOException {
        String[] sections = address.split(":");
        InetAddress addr = InetAddress.getByName(sections[0]);
        int _port = (sections.length > 1) ? Integer.parseInt(sections[1]) : 80;
        this(addr, _port, 10);
    }

    public HttpServer(InetAddress address, int port, int backlogs) throws IOException {
        this.port = port;
        this.address = address;
        this.backlogs = backlogs;
    }

    public void addHandler(String path, RequestHandler handler) {
        path = sanitizePath(path);
        String[] sections = path.split("/");
        if (rootNode == null) {
            rootNode = NodeFactory.buildNode(handler, sections, 0, null);
            if (sections.length == 0) {
                return;
            }
        }
        rootNode.addHandler(handler, sections, 0);
    }

    private String sanitizePath(String path) {
        return path.replaceAll("(~/|\\.\\./)", "");
    }

    public void Serve() throws IOException {
        try(ServerSocket sock = new ServerSocket(port, backlogs, address)) {
            socket = sock;
            while (true) {
                System.out.println("Waiting for connection...");
                Socket client = socket.accept();
                HttpRequest req = new HttpRequest(client.getInputStream());
                System.out.println(req.path);
                String[] sections = req.path.split("/");
                HttpResponse res = rootNode.handleRequest(req, sections, 0);
                res.writeResponse(client.getOutputStream());
                client.close();
            }
        }
    }
}
