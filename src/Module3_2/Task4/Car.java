package Module3_2.Task4;

public class Car extends AbstractVehicle {
    private String color;

    public Car(String type, String fuel, double fuelEfficiency, String color) {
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
        Car car = new Car("car", "Petrol", 20, "red");
        System.out.println(car.getInfo());
    }
}
