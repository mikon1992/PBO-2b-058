package exericse2;

public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        System.out.println("default shape: " + s1.toString());
        
        Shape s2 = new Shape("red", false);
        System.out.println("Custom shape: " + s2.toString());

        s2.SetColor("blue");
        s2.SetFilled(true);
        System.out.println("update custom shape: " + s2.toString());
    }
}
