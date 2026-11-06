package Module3_2.Task2;

public class Car extends AbstractVehicle {
    private String color;

    public Car(String type, String fuel, String color) {
        super(type, fuel);
        this.color = color;
    }

    @Override 
    public String getInfo() {
        return "Type: Car\nFuel: Petrol\nColor: Red";
    }
}
