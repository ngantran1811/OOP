package Module3_1.Task3;

public class Circle extends Shape {
    private double radius;

    //constructor
    public Circle(double radius, String color) {
        super(color);
        this.radius = radius;

    }

    //calculate
    @Override 
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override 
    public String toString() {
        return "Area of circle with radius " + radius;
    }

    //getter
    public double getRadius() { return radius; }

}
