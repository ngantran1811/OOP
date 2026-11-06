package Module3_2.Task1;

public class Motorcycle implements Vehicle {
    @Override
    public void start() {
        System.out.println("Motorcycle is starting...");
    }

    @Override 
    public void stop() {
        System.out.println("Motorcycle is stopping...");
    }

    @Override 
    public String getInfo() {
        return "Type: Motorcycle\nFuel: Gasoline\nColor: Black";
    }

    public static void main(String[] args) {
        Vehicle motorcycle = new Motorcycle();
        motorcycle.start();
        motorcycle.stop();
        System.out.println(motorcycle.getInfo());
    }
}

