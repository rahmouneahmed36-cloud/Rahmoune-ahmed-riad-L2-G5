package seire33;

public class TestShape {
    public static void main(String[] args) {
        Shape rect   = new Rectangle(5, 3);
        Shape circle = new Circle(4);

        System.out.println("Rectangle area:      " + rect.area());       // 15.0
        System.out.println("Rectangle perimeter: " + rect.perimeter());  // 16.0

        System.out.println("Circle area:         " + circle.area());     // 50.26...
        System.out.println("Circle perimeter:    " + circle.perimeter());// 25.13...
    }
}