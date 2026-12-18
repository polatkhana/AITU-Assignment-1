
public class Point {

    private double x;
    private double y;

    // Constructor
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Calculate distance between two points
    public double distance(Point dest) {
        double dx = this.x - dest.x;
        double dy = this.y - dest.y;

        return Math.sqrt(dx * dx + dy * dy);
    }

    // Convert point to String
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
