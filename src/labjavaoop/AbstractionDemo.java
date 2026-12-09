package labjavaoop;

public class AbstractionDemo {
    public static void main(String[] args) {
        start(new Lamp());
        start(new Projector());
    }

    private static void start(Switchable device) {
        device.turnOn();
    }
}

interface Switchable {
    void turnOn();
}

class Lamp implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("Lamp is on");
    }
}

class Projector implements Switchable {
    @Override
    public void turnOn() {
        System.out.println("Projector is warming up");
    }
}
