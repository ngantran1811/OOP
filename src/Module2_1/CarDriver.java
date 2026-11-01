package Module2_1;

public class CarDriver {
    public static void main(String[] args) {

        // create car and fill gas
        Car myCar = new Car(100,10);
        myCar.fillTank();

        System.out.println("Gasoline level: " + myCar.getGasolineLevel());

        // set right speed and control on
        myCar.setTargetSpeed(90);
        System.out.println("The target speed: " + myCar.getTargetSpeed());

        // check if reach the target with control on
        boolean isReach = myCar.turnOn();
        if (isReach) {
            System.out.println("Cruise control activated successfully!");
            System.out.println("The cruise control on: " + myCar.isControlOn());
        } else {
            System.out.println("Fail to activate cruise control!");
        }

        // check if reach with wrong speed
        myCar.setTargetSpeed(-20);
        System.out.println("The target speed: " + myCar.getTargetSpeed());
        
        isReach = myCar.isControlOn();
        if (isReach) {
            System.out.println("Cruise control activated successfully!");
        } else {
            System.out.println("Fail to activate cruise control!");
            System.out.println("The cruise control on: " + myCar.isControlOn());

        }

        System.out.println("TURN THE CRUISE CONTROL OFF");
        myCar.turnOff();
        System.out.println("The cruise control is off");

    }
}