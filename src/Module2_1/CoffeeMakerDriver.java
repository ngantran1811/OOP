package Module2_1;

public class CoffeeMakerDriver {
    public static void main(String[] args) {
        //create coffeemaker instance
        CoffeeMaker maker = new CoffeeMaker();

        maker.onOffSwitch();
        if (maker.isOn()) {
            System.out.println("The coffee maker is on");
        }

        maker.setCoffeeType("espresso");
        System.out.println("The coffee type is " + maker.getCoffeeType());

        maker.setCoffeeAmount(80);
        System.out.println("The coffee amount is " + maker.getCoffeeAmount() + "ml");

        maker.onOffSwitch();
        if (!maker.isOn()) {
            System.out.println("Coffee machine is off");
        }

    }

}
