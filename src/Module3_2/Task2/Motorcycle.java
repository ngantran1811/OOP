package Module3_2.Task2;

public class Motorcycle extends AbstractVehicle {
    private String color; 

    public Motorcycle(String type, String fuel, String color) {
        super(type, fuel);
        this.color = color;
    }
    
    @Override 
    public String getInfo() {
        return "Type: Motorcycle\nFuel: Gasoline\nColor: Black";
    }
}

