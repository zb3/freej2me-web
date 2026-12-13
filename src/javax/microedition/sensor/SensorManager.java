package javax.microedition.sensor;

public final class SensorManager {
    private SensorManager() {}

    public static SensorInfo[] findSensors(String quantity, String contextType) {
        return new SensorInfo[0];
    }

    public static SensorInfo[] findSensors(String url) {
        return new SensorInfo[0];
    }
}
