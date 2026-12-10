package transport;

import java.net.DatagramSocket;
import java.net.Socket;
import java.io.IOException;

public class TransportDemo {

    public static void main(String[] args) {

        try (Socket tcpSocket = new Socket();
             DatagramSocket udpSocket = new DatagramSocket()) {

            System.out.println("TCP connected: "
                    + tcpSocket.isConnected());

            System.out.println("UDP connected: "
                    + udpSocket.isConnected());

            System.out.println("UDP bound: "
                    + udpSocket.isBound());

            System.out.println("UDP local port: "
                    + udpSocket.getLocalPort());

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
