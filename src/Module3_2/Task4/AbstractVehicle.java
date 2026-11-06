package Module3_2.Task4;

public abstract class AbstractVehicle implements Vehicle, ElectricVehicle{
    protected String type;
    protected String fuel;
    protected double fuelEfficiency;

    
    public AbstractVehicle(String type, String fuel, double fuelEfficiency) {
        this.type = type;
        this.fuel = fuel;
        this.fuelEfficiency = fuelEfficiency;
    }
    
    @Override 
    public void start() {
        System.out.println(type + " is starting....");
    }

    @Override
    public void stop() {
        System.out.println(type + " is stopping...");
    }

    // add charge method
    @Override
    public void charge() {
        System.out.println(type +  " is charging....");
    }
    @Override 
    public double calculateFuelEfficiency() {
        return fuelEfficiency;
    }

    @Override 
    public abstract String getInfo();
}
