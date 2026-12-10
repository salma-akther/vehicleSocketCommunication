package tcp;

import java.net.Socket;
import java.net.InetSocketAddress;
import java.io.IOException;

public class ConnectionTest {

    public static void main(String[] args) {

        String host = "127.0.0.1";
        int port = 5000;

        try (Socket socket = new Socket()) {

            System.out.println("Connecting to backend...");

            long start = System.nanoTime();

            socket.connect(
                    new InetSocketAddress(host, port),
                    3000
            );

            long end = System.nanoTime();

            double duration = (end - start) / 1_000_000.0;

            System.out.println("Connection established!");
            System.out.println("Connected: "
                    + socket.isConnected());

            System.out.println("Local port: "
                    + socket.getLocalPort());

            System.out.println("Remote port: "
                    + socket.getPort());

            System.out.println("Connection time: "
                    + duration + " ms");

        } catch (IOException e) {

            System.out.println("Connection failed: "
                    + e.getMessage());
        }
    }
}
