package Module3_2.Task3;

public class ElectricCar extends AbstractVehicle {
    private  String color;

    public ElectricCar(String type, String fuel, String color) {
        super(type, fuel);
        this.color = color;
    }

    @Override 
    public void charge() {
        System.out.println(type + " is charging");
    }

    @Override
    public String getInfo() {
        return "Type:" + type + "\nFuel:" + fuel + "\nColor:"  + color ;
    }

    public static void main(String[] args) {
        ElectricCar elCar = new ElectricCar("electric car", "electricity", "red");

        elCar.start();
        elCar.charge();
        elCar.stop();
        System.out.println("\n" + elCar.getInfo());
        }
}
