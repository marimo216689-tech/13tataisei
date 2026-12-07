package tataisei.enshu1;

public class Main {
    public static void main(String[] args) {
        Shape shape1 = new Circle(4);
        Shape shape2 = new Rectangle(4, 9);

        System.out.println(shape1.area());
        System.out.println(shape2.area());
    }
}
