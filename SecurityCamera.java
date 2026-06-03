public class SecurityCamera extends Device {
    private boolean recording;

    public SecurityCamera() {
        this("Cam-001", false, false);
    }

    public SecurityCamera(String deviceId, boolean status, boolean recording) {
        super(deviceId, status);
        this.recording = recording;
    }

    public boolean isRecording() {
        return recording;
    }

    public void setRecording(boolean recording) {
        this.recording = recording;
    }

    @Override
    public void showStatus() {
        System.out.println("SecurityCamera [" + getDeviceId() + "] is " +
                (isStatus() ? "ON" : "OFF") +
                ", Recording: " + (recording ? "YES" : "NO"));
    }
}