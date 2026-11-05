package Module3_1.Task3;

public class Shape {
    public double calculateArea() {
        return 0;
    }

    //(task4) add color
    private String color;
    // constructor
    public Shape() {
        this.color = "pink";
    }

    public Shape(String color) {
        this.color = color;
    }

    // getter
    public String getColor() {
        return color;
    }

    //set
    public void setColor(String color) {
        this.color = color;
    }

}
