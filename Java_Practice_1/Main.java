public class Main {
    public static void main(String[] args) {

        Shape shape = new Shape(5, 10);
        System.out.println("Shape Information:");
        shape.showInfo();
        System.out.println();

        Rectangle rect = new Rectangle(5, 7);
        rect.showInfo();

        Circle circle = new Circle(4);
        circle.showInfo();
    }
}
