package basics;
import sensor.VehicleSensors;

import java.net.*;
import java.io.*;

public class VehicleClient {

    public static void main(String[] args) {
// new Socket("127.0.0.1", 5000), connects client to the backend
        try (Socket socket = new Socket("127.0.0.1", 5000);
             PrintWriter output = new PrintWriter(
                     socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()))) {

            System.out.println("Connected to backend");

            //String data = "CAR002,120,115,10";
            VehicleSensors sensors = new VehicleSensors();

//            String data = "CAR002,"
//                    + sensors.getSpeed() + ","
//                    + sensors.getTemperature() + ","
//                    + sensors.getBatteryLevel();
            for (int i = 1; i <= 5; i++) {

                int speed = 50 + i * 10;

                String data = "CAR002," + speed + ",95,80";

                output.println(data);

                System.out.println("Sent: " + data);

                Thread.sleep(1000);
            }
            //output.println(data);
            //sends a line of data
            //output.println(data);

            //System.out.println("Sent: " + data);

            //String response = input.readLine();

            //  System.out.println("Server response: " + response);

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}

