package sensor;

import java.util.Random;

public class VehicleSensors {

    private final Random random = new Random();

    public int getSpeed() {
        return random.nextInt(161);
    }

    public int getTemperature() {
        return 70 + random.nextInt(51);
    }

    public int getBatteryLevel() {
        return random.nextInt(101);
    }
}
