import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

// Start this server first. Run P24DatagramClient in a second terminal.
public class P24DatagramServer {
    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 45424 : Integer.parseInt(args[0]);
        try (DatagramSocket socket = new DatagramSocket(port, InetAddress.getLoopbackAddress())) {
            System.out.println("Waiting for the local client on UDP port " + socket.getLocalPort() + "...");
            DatagramPacket request = new DatagramPacket(new byte[16], 16);
            socket.receive(request);

            Scanner input = new Scanner(System.in);
            System.out.print("Enter a message for the client: ");
            byte[] data = input.nextLine().getBytes(StandardCharsets.UTF_8);
            if (data.length > 65507) {
                System.out.println("Message too long for a single datagram.");
                return;
            }

            DatagramPacket reply = new DatagramPacket(data, data.length,
                    request.getAddress(), request.getPort());
            socket.send(reply);
            System.out.println("Message sent.");
        }
    }
}
