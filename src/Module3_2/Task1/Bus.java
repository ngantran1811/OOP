package Module3_2.Task1;

public class Bus implements Vehicle{
    @Override 
    public void start() {
        System.out.println("Bus is starting....");
    }

    @Override 
    public void stop() {
        System.out.println("Bus is stopping....");
    }

    @Override 
    public String getInfo() {
        return "Type: Bus\nFuel: Diesel\nCapacity: 40 passengers";
    }

    public static void main(String[] args) {
        Vehicle bus = new Bus();
        bus.start();
        bus.stop();
        System.out.println(bus.getInfo());

    }

}
