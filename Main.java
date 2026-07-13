abstract class Shape {
    abstract void area();
}

class Rectangle extends Shape {
    void area() {
        int l = 10, b = 5;
        System.out.println("Area of Rectangle = " + (l * b));
    }
}

class Circle extends Shape {
    void area() {
        int r = 5;
        System.out.println("Area of Circle = " + (3.14 * r * r));
    }
}

public class Main {
    public static void main(String[] args) {

        Shape s;

        s = new Rectangle(); // Overriding
        s.area();

        s = new Circle();    // Overriding
        s.area();
    }
}   
