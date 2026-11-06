package Module3_2.Task4;

public class Bus extends AbstractVehicle{
    private int capacity;

    public Bus(String type, String fuel, double fuelEfficiency, int capacity) {
        super(type, fuel, fuelEfficiency);
        this.capacity = capacity;
    }

    @Override 
    public String getInfo() {
        return
               "Type: " + type + "\n" +
               "Fuel: " + fuel + "\n" +
               "Capacity: " + capacity + "\n" +
               "Fuel Efficiency: " + calculateFuelEfficiency() + " l/100km";
    }

    public static void main(String[] args) {
        Bus bus = new Bus("Bus", "Diesel", 34, 40);
        System.out.println(bus.getInfo());
    }
}
