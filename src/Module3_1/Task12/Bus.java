public class Bus extends Car {
    private int passengers; // take number of passengers

    public Bus(int passengers, double speed, double gasolineLevel) {
        super(speed, gasolineLevel);
        this.passengers = 0;
    }
    // (task2)
    // enter method
    public void passengerEnter(int count) {
        if (count > 0 ) {
            passengers += count;
            System.out.println("We have " + count + " passengers enter the bus");
        } 
    }

    //exit method 
    public void passengerExit(int count) {
        if (count >0) {
            if (passengers >= count) {
                passengers -= count; // count is for passengers leaving
                System.out.println("We have " + count + " passengers leave the bus");
            } else {
                passengers = 0;
                System.out.println("Nobody leaves");
            }
        }
    }

    // getter get the count
    public int getPassengers() {
        return passengers;
    }






}
