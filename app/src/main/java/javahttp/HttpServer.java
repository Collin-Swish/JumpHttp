package javahttp;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.HashMap;
import java.util.Set;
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

    private void handleRequest(HttpRequest request, Socket client) throws IOException {
        request.path = sanitizePath(request.path);
        String[] sections = request.path.split("/");
        HttpResponse response = rootNode.handleRequest(request, sections, 0);
        response.writeResponse(client.getOutputStream());
    }

    public void Serve1() throws IOException {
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
    public void Serve() throws IOException {
        HashMap<SocketChannel, String> connectionState = new HashMap<>();
        Selector selector = Selector.open();
        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.configureBlocking(false);
        serverChannel.register(selector, SelectionKey.OP_ACCEPT);
        serverChannel.bind(new InetSocketAddress(address, port));
        while (true) {
            selector.select();
            Set<SelectionKey> selectedKeys = selector.selectedKeys();
            
            int marker = 0;
            for (SelectionKey key : selectedKeys) {
                if (key.isAcceptable()) {
                    SocketChannel client = serverChannel.accept();
                    client.configureBlocking(false);
                    client.register(selector, SelectionKey.OP_READ);
                }
                if (key.isReadable()) {
                    SocketChannel client = (SocketChannel) key.channel();
                    HttpRequest request = new HttpRequest(client.socket().getInputStream());
                    handleRequest(request, client.socket());
                }
                marker++;
                System.out.println(marker);
            }
        }
    }
}
