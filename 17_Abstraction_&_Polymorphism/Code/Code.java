public class Code {
    public static void main(String[] args) {
        Car car = new ElectricCar();
        car.start();
        car.accelerate();
        car.brake();
        
    }
    
}

abstract class Car {
    void start() {
        System.out.println("Car started");
    }

    abstract void accelerate();

    abstract void brake();
}


class FuelCar extends Car {
    void accelerate() {
        System.out.println("Fule Car is accelerating at 5km/h");
    }

    void brake() {
        System.out.println("Fuel Car is stopping");
    }

}

class ElectricCar extends Car {
    void accelerate() {
        System.out.println("Electric Car is accelerating at 5km/h");
    }

    void brake() {
        System.out.println("Electric Car is stopping");
    }

}
