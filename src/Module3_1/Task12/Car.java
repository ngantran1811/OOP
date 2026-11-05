
public class Car {

    private double speed;
    private double gasolineLevel;

    public Car(double speed, double gasolineLevel) {
        this.speed = speed;
        this.gasolineLevel = gasolineLevel;
    }

     // getter
    public double getSpeed()
     { return speed;}
    public double getGasolineLevel() 
    { return gasolineLevel;}


    // method accelerate
    public void accelerate() {
        if (gasolineLevel > 0) 
            speed += 10;
            gasolineLevel -= 1; 
    }

    // method decelerate
    public void decelerate() {
        if (speed > 0) {
            speed -= 10;            
            if (speed < 0) {        
                speed = 0; 
        }
    }

}

}