package javahttp;
import java.io.*;
import java.net.*;
import java.nio.ByteBuffer;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) throws IOException {
        ByteBuffer buffer = ByteBuffer.allocate(1024);
        buffer.put("Hello world\r\nGoodbye world\r\n\r\nMore garbage!".getBytes());
        buffer.flip();
        System.out.println((char) buffer.get(buffer.limit()-1));
        System.out.println((char) buffer.get());
        System.out.println(buffer.position());
        buffer.compact();
        buffer.flip();
        System.out.println(buffer.position());
        System.out.println((char) buffer.get());
        System.out.println(buffer.position());

        // HttpServer server = new HttpServer("127.0.0.1:80");
        // server.addHandler("/", new TestHandler());
        // server.Serve();
        // int port = 80;
        // try (ServerSocket server = new ServerSocket(port)) {
        //     while (true) {
        //         Socket client = server.accept();
        //         HttpRequest request = new HttpRequest(client.getInputStream());
        //         System.out.printf("Method: %s\n", request.method.toString());
        //         System.out.printf("Path: %s\n", request.path);
        //         System.out.printf("Version: %s\n", request.version);
        //         HttpResponse response = new HttpResponse();
        //         response.statusCode = StatusCode.OK;
        //         response.setBody("<h1>Hello bitch</h1>".getBytes());
        //         response.writeResponse(client.getOutputStream());
        //         client.close();
        //     }
        // } catch (IOException e) {
        //     System.err.println(e);
        // }
    }
}
