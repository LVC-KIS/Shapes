public class Triangle extends Shape {
    private double sideA, sideB, sideC;

    public Triangle(double sideA, double sideB, double sideC,
                    String color, boolean filled) {
        super(color, filled);
        if (sideA <= 0 || sideB <= 0 || sideC <= 0)
            throw new InvalidShapeException("All sides must be positive.");
        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA)
            throw new InvalidShapeException(
                "Invalid triangle: sides " + sideA + ", " + sideB + ", " +
                sideC + " violate the triangle inequality.");
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double getArea() {
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
    @Override
    public double getPerimeter() { return sideA + sideB + sideC; }

    @Override
    public void resize(double factor) {
        if (factor <= 0)
            throw new InvalidShapeException(
                "Resize factor must be positive. Got: " + factor);
        sideA *= factor;
        sideB *= factor;
        sideC *= factor;
    }

    @Override
    public String toString() {
        return "Triangle[Sides: " + sideA + ", " + sideB + ", " + sideC +
               ", Color: " + color + ", Filled: " + filled +
               ", Area: " + String.format("%.2f", getArea()) +
               ", Perimeter: " + String.format("%.2f", getPerimeter()) + "]";
    }
}