package Module2_1;

public class CoffeeMaker {
    // Declaring 3 private instance variables
    private String coffeeType;
    private int coffeeAmount;
    private boolean isOn;

    // create constructor 
    public CoffeeMaker() {
        this.coffeeType = "normal";
        this.coffeeAmount = 10;
        this.isOn = false;
    }

    // Toggle on/off state
    public void onOffSwitch() {
        this.isOn = !this.isOn;
    }

    // Check if device is on or off
    public boolean isOn() {
        return this.isOn;
    }

    // Set coffee type (Only works when device is ON)
    public void setCoffeeType(String coffeeType) {
        if (this.isOn) {
            this.coffeeType = coffeeType;
        }
    }

    // Get coffee type
    public String getCoffeeType() {
        return this.coffeeType;
    }

    // Set coffee amount
    public void setCoffeeAmount(int coffeeAmount) {
        if (this.isOn && coffeeAmount >= 10 && coffeeAmount <= 80) {
            this.coffeeAmount = coffeeAmount;
        }
    }

    // Get coffee amount
    public int getCoffeeAmount() {
        return this.coffeeAmount;
    }
}