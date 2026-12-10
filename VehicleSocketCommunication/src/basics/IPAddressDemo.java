package basics;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class IPAddressDemo {
    /*
     Java provides a built-in class called InetAdress
     for working with IP Adresses and hostname
     */
    public static void main(String[] args) {

        String[] addresses = {
                "127.0.0.1",
                "192.168.1.10",
                "8.8.8.8"
        };
        for (String address : addresses) {
            InetAddress inet = null;
            try {
                inet = InetAddress.getByName(address);
                System.out.println("Is Lookup " + address +": " + inet.isLoopbackAddress());
            } catch (UnknownHostException e) {
                System.out.println("Network error: "
                        + e.getMessage());
            }
        }

        try {

            InetAddress local = InetAddress.getLocalHost();

            System.out.println("Host name: "
                    + local.getHostName());

            System.out.println("IP address: "
                    + local.getHostAddress());

            InetAddress loopback =
                    InetAddress.getByName("127.0.0.1");

            System.out.println("Loopback address: "
                    + loopback.getHostAddress());

            System.out.println("Is loopback: "
                    + loopback.isLoopbackAddress());

        } catch (UnknownHostException e) {

            System.out.println("Network error: "
                    + e.getMessage());
        }
    }
}
