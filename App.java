import com.sun.net.httpserver.*;
import java.io.*;
import java.net.*;
public class App {
  public static void main(String[] args) throws Exception {
    HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
    server.createContext("/", ex -> {
      byte[] r = "Hello from Varsha Devops Project".getBytes();
      ex.sendResponseHeaders(200,r.length);
      ex.getResponseBody().write(r);
      ex.close();
    });
    server.start();
    System.out.println("App running on port 8080");
  }
}
