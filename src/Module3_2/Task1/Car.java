package Module3_2.Task1;

public class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("Car is starting...");
    }

    @Override 
    public void stop() {
        System.out.println("Car is stopping...");
    }

    @Override 
    public String getInfo() {
        return "Type: Car\nFuel: Petrol\nColor: Red";
    }

    public static void main(String[] args) {
        Vehicle car = new Car();
        car.start();
        car.stop();
        System.out.println(car.getInfo());
    }
}
