package Facade;

public class VideoProjector {
    public void turnOn() {
        System.out.println("Видеопроектор включен.");
    }

    public void setResolution(String resolution) {
        System.out.println("Разрешение видеопроектора установлено на " + resolution + ".");
    }

    public void turnOff() {
        System.out.println("Видеопроектор выключен.");
    }
}