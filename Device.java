public abstract class Device {
    private String deviceId;
    private boolean status;

    // Default constructor (Constructor Chaining)
    public Device() {
        this("Unknown", false);
    }

    // Parameterized constructor
    public Device(String deviceId, boolean status) {
        this.deviceId = deviceId;
        this.status = status;
    }

    // Getters and Setters (Encapsulation)
    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    // Method Overloading
    public void turnOn() {
        status = true;
        System.out.println(deviceId + " is ON");
    }

    public void turnOn(int delay) {
        System.out.println("Turning ON " + deviceId + " after " + delay + " seconds...");
        try {
            Thread.sleep((long) delay * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Turn on interrupted for " + deviceId);
            return;
        }
        status = true;
        System.out.println(deviceId + " is ON");
    }

    public void turnOff() {
        status = false;
        System.out.println(deviceId + " is OFF");
    }

    // Subclasses must implement status presentation
    public abstract void showStatus();
}