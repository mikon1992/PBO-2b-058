package exercise1;
public class Circle { 
private double radius;
private String color;

public Circle() { 
radius = 1.0;
color = "red";
}

public Circle(double r) { 
radius = r;
color = "red";
}

public Circle(double r, String c) {
    radius = r;
    color = c;
}

public double getRadius() {
return radius;
}

public double getArea() {
return radius*radius*Math.PI;
}

public String GetColor() {
    return color;
}

public void SetColor(String color) {
    this.color = color;
}

public String toString() {
return "Circle[radius=" + radius + " color=" + color + "]";
}}