package javahttp;
import java.io.*;
import java.net.*;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        int port = 80;
        try (ServerSocket server = new ServerSocket(port)) {
            while (true) {
                Socket client = server.accept();
                HttpRequest request = new HttpRequest(client.getInputStream());
                System.out.printf("Method: %s\n", request.method.toString());
                System.out.printf("Path: %s\n", request.path);
                System.out.printf("Version: %s\n", request.version);
                HttpResponse response = new HttpResponse();
                response.statusCode = StatusCode.OK;
                response.version = "HTTP/1.1";
                response.setBody("<h1>Hello bitch</h1>".getBytes());
                response.writeResponse(client.getOutputStream());
                client.close();
            }
        } catch (UnknownHostException e) {
            System.err.println(e);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
