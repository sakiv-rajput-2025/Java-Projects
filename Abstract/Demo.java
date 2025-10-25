
abstract class Car {
    public abstract void drive();

    public abstract void fly();

    public void PlayMusic() {
        System.out.println("Playing music");
    }
}

abstract class BMW extends Car {
    public void drive() {
        System.out.println("Driving BMW");
    }
}

class Audi extends BMW {
    public void fly() {
        System.out.println("Flying Audi");
    }
}

public class Demo {
    public static void main(String[] args) {
        Car car = new Audi();
        car.drive();
        car.fly();
        car.PlayMusic();
    }
}
