package Module3_2.Task4;

public class ElectricMotorcycle extends AbstractVehicle{
    private String color;

    public ElectricMotorcycle(String type, String fuel, double fuelEfficiency, String color) {
        super(type, fuel, fuelEfficiency);
        this.color = color;
    }

    @Override 
    public void charge() {
        System.out.println(type + " is charging");
    }

    @Override 
    public String getInfo() {
        return "Type: " + type + "\n" +
               "Fuel: " + fuel + "\n" +
               "Color " + color + "\n" +
               "Fuel Efficiency: " + calculateFuelEfficiency() + " kwh/km";
    }

    public static void main(String[] args) {
        ElectricMotorcycle elMotor= new ElectricMotorcycle("Electric Motorcycle", "Electricity", 45, "Black");
        System.out.println("\n" + elMotor.getInfo());
        }


}
