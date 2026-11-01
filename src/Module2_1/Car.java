package Module2_1;

public class Car {

    private double speed;
    private double gasolineLevel;
    private String typeName;
    private double gasolineTankCapacity; // add gasolineTankCapacity

    //this for task 4
    private double targetSpeed;
    private boolean isControlOn = false;
    private final double minSpeed = 10;
    private final double maxSpeed = 100;

    public Car(String typeName, double gasolineTankCapacity) {
        this.speed = 0; 
        this.gasolineLevel = 0;
        this.typeName = typeName;
        this.gasolineTankCapacity = gasolineTankCapacity;
    }

    // add 2 constructors
    public Car(double gasolineTankCapacity, double speed) {
        this.gasolineTankCapacity = gasolineTankCapacity;
        this.speed = speed;
        this.gasolineLevel = 0;
    }

    public void accelerate() {
        if (gasolineLevel > 0)
            speed += 10;
        else
            speed = 0;
    }
    // for rask 4, set target speed
    public void setTargetSpeed(double targetSpeed) {
        this.targetSpeed = targetSpeed;
    }

    public double getTargetSpeed() {
        return this.targetSpeed;
    }

    public boolean isControlOn() {
        return this.isControlOn;
    }
    public boolean turnOff() {
        return this.isControlOn = false;
    }
    // check if the target speed is within the range of minSpeed and maxSpeed
    public boolean turnOn() {
        if (targetSpeed >= minSpeed && targetSpeed <= maxSpeed) {
            this.isControlOn = true;
            return true;
        } else {
            this.isControlOn = false; // set isControlOn to false if target speed is out of range
            return false;
        }
    }

    void decelerate(int amount) {
        if (gasolineLevel > 0) {
            if (amount > 0)
                speed = Math.max(0, speed - amount);
        } else
            speed = 0;
    }

    double getSpeed() {
        return speed;
    }

    String getTypeName() {
        return typeName;
    }

    void fillTank() {
        gasolineLevel = 100;
    }

    double getGasolineLevel() {
        return gasolineLevel;
    }
}