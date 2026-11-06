package Module3_2.Task3;

public class ElectricMotorcycle extends AbstractVehicle{
    private String color;

    public ElectricMotorcycle(String type, String fuel, String color) {
        super(type, fuel);
        this.color = color;
    }

    @Override 
    public void charge() {
        System.out.println(type + " is charging");
    }

    @Override
    public String getInfo() {
        return "Type:" + type + "\nFuel:" + fuel + "\nColor:" + color ;
    }

    public static void main(String[] args) {
        ElectricMotorcycle elMotor= new ElectricMotorcycle("Electric Motorcycle", "Electricity", "Black");

        elMotor.start();
        elMotor.charge();
        elMotor.stop();
        System.out.println("\n" + elMotor.getInfo());
        }



}
