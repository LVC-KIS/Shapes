public abstract class Shape {
    protected String color = "white";
    protected boolean filled;

    public Shape() { }

    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    public String getColor()         { return color; }
    public void setColor(String c)   { this.color = c; }
    public boolean isFilled()        { return filled; }
    public void setFilled(boolean f) { this.filled = f; }

    public abstract double getArea();
    public abstract double getPerimeter();
    public abstract void resize(double factor);

    @Override
    public String toString() {
        return "Shape[Color: " + color + ", Filled: " + filled +
               ", Area: " + String.format("%.2f", getArea()) +
               ", Perimeter: " + String.format("%.2f", getPerimeter()) + "]";
    }
}