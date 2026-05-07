package seire33;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius; // π × r²
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;      // 2 × π × r
    }
}
