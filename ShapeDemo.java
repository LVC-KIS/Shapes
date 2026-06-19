public class ShapeDemo {

    public static void printAreas(Shape[] shapes) {
        System.out.println("\n--- Areas of All Shapes ---");
        for (int i = 0; i < shapes.length; i++) {
            System.out.println(shapes[i].getClass().getSimpleName() +
                " -> Area = " + String.format("%.2f", shapes[i].getArea()));
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape biggest = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > biggest.getArea())
                biggest = shapes[i];
        }
        return biggest;
    }

    public static void main(String[] args) {

        Circle    c = new Circle(5.0, "red", true);
        Rectangle r = new Rectangle(4.0, 6.0, "blue", false);
        Triangle  t = new Triangle(3.0, 4.0, 5.0, "green", true);

        Shape[] shapes = { c, r, t };

        System.out.println("--- Shape Details ---");
        for (int i = 0; i < shapes.length; i++) System.out.println(shapes[i]);

        printAreas(shapes);

        Shape big = largest(shapes);
        System.out.println("\n--- Largest Shape ---");
        System.out.println(big);

        System.out.println("\n--- Resize Circle by factor 2 ---");
        System.out.println("Before: " + c);
        c.resize(2);
        System.out.println("After:  " + c);

        System.out.println("\n--- Invalid Triangle (1, 2, 10) ---");
        try {
            Triangle bad = new Triangle(1, 2, 10, "yellow", false);
        } catch (InvalidShapeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- Negative Radius ---");
        try {
            Circle bad = new Circle(-3.0, "purple", true);
        } catch (InvalidShapeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n--- Invalid Resize Factor ---");
        try {
            r.resize(-1);
        } catch (InvalidShapeException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}