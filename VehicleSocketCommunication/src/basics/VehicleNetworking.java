package basics;

//class VehicleClient {
//
//    public String generateData() {
//        return "CAR001,80,95,15";
//    }
//}

//class BackendServer {
//    private static final int MAX_TEMPARATURE = 105;
//    private static final int MIN_BATTERY = 20;
//
//    public void processData(String data) {
//
//        String[] values = data.split(",", -1);
//
//        if (values.length < 4) {
//            System.out.println("Error: Invalid vehicle data");
//            return;
//        }
//
//        String vehicleId = values[0];
//        int speed = Integer.parseInt(values[1]);
//        int temperature = Integer.parseInt(values[2]);
//        int battery = Integer.parseInt(values[3]);
//
//        System.out.println("Vehicle: " + vehicleId);
//        System.out.println("Speed: " + speed + " km/h");
//        System.out.println("Temperature: " + temperature);
//        System.out.println("Battery: " + battery);
//
//
//        if (temperature > MAX_TEMPARATURE) {
//            System.out.println("WARNING: High temperature");
//        }
//        else if (battery < MIN_BATTERY) {
//            System.out.println("WARNING: Low battery");
//        }
//
//        else {
//            System.out.println("Vehicle status: Normal");
//        }
//    }
//}

//public class VehicleNetworking {
//
//    public static void main(String[] args) {
//
//        VehicleClient client = new VehicleClient();
//        BackendServer server = new BackendServer();
//
//        String data = client.generateData();
//
//        server.processData(data);
//    }
//}
