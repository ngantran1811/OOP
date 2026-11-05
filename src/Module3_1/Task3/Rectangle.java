package Module3_1.Task3;

public class Rectangle extends Shape {
    private double width;
    private double height;

    //constructor
    public Rectangle(double width, double height, String color) {
        super(color);
        this.width = width;
        this.height = height;

    }

    // calculate
    @Override 
    public double calculateArea() {
        return width * height;
    }

    @Override 
    public String toString() {
        return "Area of rectangle with width " + width + " and height " + height;

    }
    //getter
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

}
