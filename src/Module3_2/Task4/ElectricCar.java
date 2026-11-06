package Module3_2.Task4;

public class ElectricCar extends AbstractVehicle {
    private  String color;

    public ElectricCar(String type, String fuel, double fuelEfficiency, String color) {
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
               "Color: " + color + "\n" +
               "Fuel Efficiency: " + calculateFuelEfficiency() + " kwh/km";
    }

    public static void main(String[] args) {
        ElectricCar elCar = new ElectricCar("Electric Car", "Electricity", 0.15, "Red");

        System.out.println("\n" + elCar.getInfo());
    }



}
