package udp;

import java.net.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class UDPVehicleClient {

    public static void main(String[] args) {

        try (DatagramSocket socket =
                     new DatagramSocket()) {

            InetAddress address =
                    InetAddress.getLoopbackAddress();

            for (int i = 1; i <= 10; i++) {

                int speed = 50 + i * 10;

                String data = "CAR002," + speed + ",95,80";

                // Convert data into bytes
                byte[] buffer =
                        data.getBytes(StandardCharsets.UTF_8);
                // Create a DatagramPacket
                DatagramPacket packet =
                        new DatagramPacket(
                                buffer,
                                buffer.length,
                                address,
                                5000
                        );
                // Send the packet
                socket.send(packet);

                System.out.println("Sent: " + data);
                Thread.sleep(1000);
            }
            //String data = "CAR002,120,115,10";



        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
