interface Shape {
    void draw();
    double getArea();
}

// Circle Class
class Circle implements Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public void draw() {
        System.out.println("Drawing Circle");
    }

    public double getArea() {
        return 3.14 * radius * radius;
    }
}

// Rectangle Class
class Rectangle implements Shape {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public void draw() {
        System.out.println("Drawing Rectangle");
    }

    public double getArea() {
        return length * breadth;
    }
}
public class Exprement {
    public static void main(String[] args){
        Circle c = new Circle(5);
        c.draw();
        System.out.println("Area of Circle = " + c.getArea());

        Rectangle r = new Rectangle(4, 6);
        r.draw();
        System.out.println("Area of Rectangle = " + r.getArea());
    }
}
