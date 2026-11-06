package Module3_2.Task2;

public class Bus extends AbstractVehicle{
    private int capacity;

    public Bus(String type, String fuel, int capacity) {
        super(type, fuel);
        this.capacity = capacity;
    }

    @Override 
    public String getInfo() {
        return "Type: Bus\nFuel: Diesel\nCapacity: 40 passengers";
    }

}
