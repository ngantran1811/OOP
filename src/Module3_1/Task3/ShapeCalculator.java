package Module3_1.Task3;

public class ShapeCalculator {
    public static void main(String[] args) {
        System.out.println("Calculating the shape");

        // make a array
        Shape[] shapes = new Shape[] {
            new Circle(4, "pink"),
            new Rectangle(2,4, "blue"),
            new Triangle(3,5, "black")
        };

        //check in the loop
        for (Shape shape: shapes) {
            System.out.println("The area of " + shape + ": " + shape.calculateArea() + " with color " + shape.getColor());
        }
    }
}
