public class Code2 {
    public static void main(String[] args) {
        Car car = new ElectricCar();
        car.start();
        car.accelerate();
        car.brake();

    }
}

interface Car {
    
    void start();

    void accelerate();

    void brake();


}

class FuelCar implements Car {
    @Override
    public void start() {

        System.out.println("Fuel car is started");
    }
    public void accelerate() {
        System.out.println("Fule Car is accelerating at 5km/h");
    }

   public  void brake() {
        System.out.println("Fuel Car is stopping");
    }

}

class ElectricCar implements Car {
    
    @Override
    public void start() {

        System.out.println("Electric car is started");
    }

    public void accelerate() {
        System.out.println("Electric Car is accelerating at 5km/h");
    }

    public void brake() {
        System.out.println("Electric Car is stopping");
    }

}
