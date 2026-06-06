package javahttp;
import java.io.*;
import java.net.*;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) throws IOException {
        HttpServer server = new HttpServer("127.0.0.1:80");
        server.addHandler("/", new TestHandler());
        server.Serve();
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
