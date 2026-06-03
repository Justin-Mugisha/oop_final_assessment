public class SmartLight extends Device {
    private int brightness;

    public SmartLight() {
        this("Light-001", false, 50);
    }

    public SmartLight(String deviceId, boolean status, int brightness) {
        super(deviceId, status); // Constructor chaining
        this.brightness = brightness;
    }

    public int getBrightness() {
        return brightness;
    }

    public void setBrightness(int brightness) {
        if (brightness < 0) {
            this.brightness = 0;
        } else if (brightness > 100) {
            this.brightness = 100;
        } else {
            this.brightness = brightness;
        }
    }

    @Override
    public void showStatus() {
        System.out.println("SmartLight [" + getDeviceId() + "] is " +
                (isStatus() ? "ON" : "OFF") + ", Brightness: " + brightness);
    }
}