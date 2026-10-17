package exericse2;

public class Shape {
    private String color;
    private boolean filled;

    public Shape() {
        this.color = "green";
        this.filled = true;
    }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String GetColor() {
        return color;
    }

    public void SetColor(String color) {
        this.color = color;
    }

    public boolean IsFilled() {
        return filled;
    }

    public void SetFilled(boolean filled) {
        this.filled = filled;
    }

    @Override
    public String toString() {
        String fillStatus = filled ? "filled" : "not filled";
        return "A Shape with color of" + color + "and" + fillStatus;
    }
}
