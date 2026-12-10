package udp;

import java.net.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class UDPBackendServer {

    public static void main(String[] args) {

        try (DatagramSocket socket =
                     new DatagramSocket(
                             5000,
                             InetAddress.getLoopbackAddress())) {

            System.out.println("UDP backend started");

            byte[] buffer = new byte[1024];

            while (true) {

                DatagramPacket packet =
                        new DatagramPacket(
                                buffer, buffer.length);

                socket.receive(packet);

                String data = new String(
                        packet.getData(),
                        packet.getOffset(),
                        packet.getLength(),
                        StandardCharsets.UTF_8
                );

                System.out.println("Received: " + data);

                System.out.println("Sender IP: "
                        + packet.getAddress());

                System.out.println("Sender port: "
                        + packet.getPort());
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}