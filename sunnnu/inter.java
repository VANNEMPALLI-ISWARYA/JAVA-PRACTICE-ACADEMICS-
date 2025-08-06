interface Vehicle {
    void start();

    void stop();
}

class Car implements Vehicle {

    public void start() {
        System.out.println("Car started");
    }

    public void stop() {
        System.out.println("Car stopped");
    }
}

class Bike implements Vehicle {
    public void start() {
        System.out.println("bike started");
    }

    public void stop() {
        System.out.println("bike stopped");
    }

}

public class inter {
    public static void main(String[] args) {
        Car o = new Car();
        o.start();
        o.stop();
        Bike o1 = new Bike();
        o1.start();
        o1.stop();

    }

}
