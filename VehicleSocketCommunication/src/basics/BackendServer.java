package basics;

import java.net.*;
import java.io.*;

public class BackendServer {
    private static final int MAX_TEMPARATURE = 105;
    private static final int MIN_BATTERY = 20;

    public static void processData(String data) {

        String[] values = data.split(",", -1);

        if (values.length < 4) {
            System.out.println("Error: Invalid vehicle data");
            return;
        }

        String vehicleId = values[0];
        int speed = Integer.parseInt(values[1]);
        int temperature = Integer.parseInt(values[2]);
        int battery = Integer.parseInt(values[3]);

        System.out.println("Vehicle: " + vehicleId);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Temperature: " + temperature);
        System.out.println("Battery: " + battery);


        if (temperature > MAX_TEMPARATURE) {
            System.out.println("WARNING: High temperature");
        }
        else if (battery < MIN_BATTERY) {
            System.out.println("WARNING: Low battery");
        }

        else {
            System.out.println("Vehicle status: Normal");
        }
    }

    public static void main(String[] args) {
        //new ServerSocket()..create a new TCP listener on localhost, port 5000
        try (ServerSocket server = new ServerSocket(
                5000, 50, InetAddress.getByName("127.0.0.1"))) {

            System.out.println("Backend started on port 5000");
            System.out.println("Waiting for vehicle...");
//server.accept(), waits for an incoming client connection
            try (Socket client = server.accept();
                 //client.getInputStream(),provides access to incoming bytes
                 BufferedReader input = new BufferedReader(
                         new InputStreamReader(client.getInputStream()));
                 //client.getOutputStream(), provides access to outgoing bytes
                 PrintWriter output = new PrintWriter(
                         client.getOutputStream(), true)) {

                System.out.println("Vehicle connected!");
                // input.readLine(), Reads a line of incoming data
                String data;

                while ((data = input.readLine()) != null) {

                    System.out.println("Received: " + data);
                    processData(data);
                }

                //String data = input.readLine();
                System.out.println("Received: " + data);

                //output.println("Data received successfully");
            }

        } catch (IOException e) { // handles communication related errors
            System.out.println("Server error: " + e.getMessage());
        }
    }
}



