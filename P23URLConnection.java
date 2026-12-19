import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;

// Run from the source folder to read this file offline, or supply a URL as an argument.
public class P23URLConnection {
    public static void main(String[] args) {
        try {
            URL url = args.length == 0
                    ? Paths.get("P23URLConnection.java").toUri().toURL()
                    : URI.create(args[0]).toURL();

            System.out.println("URL: " + url);
            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Host: " + url.getHost());
            System.out.println("Port: " + url.getPort());
            System.out.println("Default port: " + url.getDefaultPort());
            System.out.println("Path: " + url.getPath());
            System.out.println("Query: " + url.getQuery());
            System.out.println("Fragment: " + url.getRef());

            URLConnection connection = url.openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            connection.connect();
            System.out.println("Content type: " + connection.getContentType());
            System.out.println("Length in bytes: " + connection.getContentLengthLong());

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                System.out.println("First five lines:");
                for (int i = 0; i < 5; i++) {
                    String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    System.out.println(line);
                }
            }
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Unable to read URL: " + e.getMessage());
        }
    }
}
