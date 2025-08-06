public class Triangle {
    private double sideA;
    private double sideB;
    private double sideC;
    private static int objectCounter = 0;

    // Default constructor
    public Triangle() {
        this.sideA = 1.0;
        this.sideB = 1.0;
        this.sideC = 1.0;
        objectCounter++;
    }

    // One-parameter constructor
    public Triangle(double s) {
        this.sideA = s;
        this.sideB = s;
        this.sideC = s;
        objectCounter++;
    }

    // Two-parameter constructor 
    public Triangle(double x, double y) {
        this.sideA = x;
        this.sideB = x;
        this.sideC = y;
        objectCounter++;
    }

    // Three-parameter constructor
    public Triangle(double x, double y, double z) {
        this.sideA = x;
        this.sideB = y;
        this.sideC = z;
        objectCounter++;
    }

    // Copy constructor 
    public Triangle(Triangle t) {
        this.sideA = t.sideA;
        this.sideB = t.sideB;
        this.sideC = t.sideC;
        objectCounter++;
    }

    // Getters and Setters
    public double getSideA() {
        return sideA;
    }

    public void setSideA(double sideA) {
        this.sideA = sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public void setSideB(double sideB) {
        this.sideB = sideB;
    }

    public double getSideC() {
        return sideC;
    }

    public void setSideC(double sideC) {
        this.sideC = sideC;
    }

    public static int objectCount() {
        return objectCounter;
    }

    public double perimeter() {
        return sideA + sideB + sideC;
    }

    public boolean isRightAngled() {
        double a = sideA, b = sideB, c = sideC;
        // Sort sides
        double[] sides = {a, b, c};
        java.util.Arrays.sort(sides);
        return Math.abs(sides[0] * sides[0] + sides[1] * sides[1] - sides[2] * sides[2]) < 0.0001;
    }

    // toString method
    @Override
    public String toString() {
        return "Triangle{" +
                "sideA=" + sideA +
                ", sideB=" + sideB +
                ", sideC=" + sideC +
                ", perimeter=" + perimeter() +
                ", isRightAngled=" + isRightAngled() +
                '}';
    }
}
