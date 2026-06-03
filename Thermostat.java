public class Thermostat extends Device {
    private double temperature;

    public Thermostat() {
        this("Thermo-001", false, 22.0);
    }

    public Thermostat(String deviceId, boolean status, double temperature) {
        super(deviceId, status);
        this.temperature = temperature;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        if (temperature < 5.0) {
            this.temperature = 5.0;
        } else if (temperature > 35.0) {
            this.temperature = 35.0;
        } else {
            this.temperature = temperature;
        }
    }

    @Override
    public void showStatus() {
        String temp = String.format("%.1f", temperature);
        System.out.println("Thermostat [" + getDeviceId() + "] is " +
            (isStatus() ? "ON" : "OFF") + ", Temperature: " + temp + "\u00B0C");
    }
}