public class Main {
    public static void main(String[] args) {

        // normal car
        Car normalCar = new Car(20,70);
        normalCar.accelerate();
        System.out.println("Normal Car with speed is " + normalCar.getSpeed() + " and gasoline level is " + normalCar.getGasolineLevel() );
       
        // sports car
        SportsCar sportsCar = new SportsCar(70,100);
        sportsCar.accelerate();
        System.out.println("Sports Car with speed is " + sportsCar.getSpeed() + " and gasoline level is " + sportsCar.getGasolineLevel() );

        //passenger enter the bus
        Bus bus = new Bus(10,20,30);

        bus.passengerEnter(5);
        System.out.println("The number of passenger left: " + bus.getPassengers());

        bus.passengerExit(3);
        System.out.println("The number of passenger left: " + bus.getPassengers());

    }

    

}
