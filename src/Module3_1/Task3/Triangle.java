package Module3_1.Task3;

public class Triangle extends Shape {
    private double base;
    private double height;

    //constructor
    public Triangle(double base, double height, String color) {
        super(color);
        this.base = base;
        this.height = height;
    }

    //calculate
    @Override 
    public double calculateArea() {
        return 0.5 * base * height;
    }

    @Override 
    public String toString() {
        return "Area of triangle with base " + base + " and height " +height;
    }

    //getter
    public double getBase() {
        return base;
    }

    public double getHeight() {
        return height;
    }

}
