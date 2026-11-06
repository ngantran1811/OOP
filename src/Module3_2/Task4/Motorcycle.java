package Module3_2.Task4;

public class Motorcycle extends AbstractVehicle {
    private String color; 

    public Motorcycle(String type, String fuel, double fuelEfficiency, String color) {
        super(type, fuel, fuelEfficiency);
        this.color = color;
    }
    
    @Override 
    public String getInfo() {
        return "Type: " + type + "\n" +
               "Fuel: " + fuel + "\n" +
               "Color " + color + "\n" +
               "Fuel Efficiency: " + calculateFuelEfficiency() + "MPG";
    }

    public static void main(String[] args) {
        Motorcycle motorcycle = new Motorcycle("motorcycle", "Diesel",60, "black");
        System.out.println(motorcycle.getInfo());
}
}
