package Facade;

public class LightingSystem {
    public void turnOn() {
        System.out.println("Освещение включено.");
    }

    public void setBrightness(int level) {
        System.out.println("Яркость освещения установлена на " + level + ".");
    }

    public void turnOff() {
        System.out.println("Освещение выключено.");
    }
}