interface Playable {
    void play();
}

abstract class MusicDevice {
    abstract void connect();

    private String brand;

    MusicDevice(String brand) {
        this.brand = brand;
    }

    void info() {
        System.out.println("music player: " + brand);
    }

}

class CDPlayer extends MusicDevice implements Playable {

    CDPlayer(String brand) {
        super(brand);
    }

    @Override
    void connect() {
        System.out.println("Connecting to CD...");
    }

    @Override
    public void play() {
        System.out.println("Play music from CD...");
    }
}

class Smartphone extends MusicDevice implements Playable {

    Smartphone(String brand) {
        super(brand);
    }

    @Override
    void connect() {
        System.out.println("Connecting bluetooth...");
    }

    @Override
    public void play() {
        System.out.println("Playing music from spotify...");
    }
}

public class MyInfo {

    public static void main(String[] args) {
        CDPlayer CDPlayer = new CDPlayer("sony");
        CDPlayer.connect();
        CDPlayer.info();
        CDPlayer.play();

        Smartphone Smartphone = new Smartphone("sony");
        Smartphone.connect();
        Smartphone.info();
        Smartphone.play();

    }

}
