public class SportsCar extends Car {
    // private double speed;
    // private double gasolineLevel;

    public SportsCar(double speed, double gasolineLevel) {
        super(speed, gasolineLevel);
        
    }

    @Override
    public void accelerate() {
        super.accelerate();
        super.accelerate();  // make it double
    }

    @Override 
    public void decelerate() {
        super.decelerate();
        super.decelerate();
    }
}

