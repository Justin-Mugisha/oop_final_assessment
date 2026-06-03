public class SmartHomeSystem {
    public static void main(String[] args) {

        SmartLight light = new SmartLight();
        Thermostat thermostat = new Thermostat();
        SecurityCamera camera = new SecurityCamera();

        System.out.println("===== SMART HOME SIMULATION =====");

        light.turnOn();
        light.setBrightness(80);
        light.showStatus();

        System.out.println();

        thermostat.turnOn(3);
        thermostat.setTemperature(25.5);
        thermostat.showStatus();

        System.out.println();

        camera.turnOn();
        camera.setRecording(true);
        camera.showStatus();

        System.out.println();

        camera.turnOff();
        camera.showStatus();
    }
}
