import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;

// Run after P24DatagramServer. Type the message in the server terminal.
public class P24DatagramClient {
    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 45424 : Integer.parseInt(args[0]);
        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress server = InetAddress.getLoopbackAddress();
            byte[] ready = "Ready".getBytes(StandardCharsets.UTF_8);
            socket.send(new DatagramPacket(ready, ready.length, server, port));

            System.out.println("Waiting for the server's message...");
            socket.setSoTimeout(120000);
            byte[] buffer = new byte[65507];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            socket.receive(reply);
            String message = new String(reply.getData(), 0, reply.getLength(), StandardCharsets.UTF_8);
            System.out.println("Server says: " + message);
        } catch (SocketTimeoutException e) {
            System.out.println("No reply. Start the server first and run the client again.");
        }
    }
}
