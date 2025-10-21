public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super(radius, radius);
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void showInfo() {
        System.out.println("Circle Information:");
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + String.format("%.2f", getArea()));
        System.out.println("Circumference: " + String.format("%.2f", getCircumference()));
        System.out.println();
    }
}

