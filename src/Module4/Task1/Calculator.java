package Module4.Task1;

public class Calculator {
    private int value;

    public Calculator() {
        this.value = 0;
    }

    public void reset() {
        this.value = 0;
    }

    public int getValue() {
        return this.value;
    }

    // public void add(int number) {
    //     this.value += number;
    // }   

    
    // add a positive integer to the calculator's value
    public void add(int number) {
        if (number > 0) {
            this.value += number;
        } else {
            System.out.println("Please provide a positive integer to add.");
        }
    }





    

}
