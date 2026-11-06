package Module3_2.Task2;

public abstract class AbstractVehicle implements Vehicle {
    protected String type;
    protected String fuel;
    
    public AbstractVehicle(String type, String fuel) {
        this.type = type;
        this.fuel = fuel;
    }
    
    @Override 
    public void start() {
        System.out.println(type + " is starting....");
    }

    @Override
    public void stop() {
        System.out.println(type + " is stopping...");
    }

    @Override 
    public abstract String getInfo();
}
