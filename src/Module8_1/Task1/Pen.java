package Task1;
public class Pen {
    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");
        private final String color;
        Color(String color) { this.color = color; }
        @Override public String toString() { return color; }
    }

    // instance variables for color and Caponoff
    private Color color;
    private boolean isCapOn;

    // constructor with red color
    public Pen() {
        this.color = Color.RED;
        this.isCapOn = true;
    }

    public Pen(Color color) {
        this.color = color;
        this.isCapOn = true;
    }

    // remove the cap for drawing
    public void capOff() {
        this.isCapOn = false;
    }

    // put the cap back
    public void capOn() {
        this.isCapOn = true;
    }

    // update
    public void changeColor(Color color) {
        this.color = color;
    }

    // return the message
    public String draw() {
        if (this.isCapOn) {
            return "";
        }
        return "Drawing " + this.color.toString();
    }
}