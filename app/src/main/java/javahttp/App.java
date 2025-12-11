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
                client.close();
            }
        } catch (UnknownHostException e) {
            System.err.println(e);
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
