
import java.util.ArrayList;

public class Shape {

    private final ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point)
    public void addPoint(Point p) {
        points.add(p);
    }

    // Calculate distance between two points
    private double getSideLength(int index) {
        int next = (index + 1) % points.size();
        return points.get(index).distance(points.get(next));
    }

    // calculatePerimeter()
    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size(); i++) {
            perimeter += getSideLength(i);
        }

        return perimeter;
    }

    // getAverageSide()
    public double getAverageSide() {
        if (points.isEmpty()) {
            return 0;
        }

        return calculatePerimeter() / points.size();
    }

    // getLongestSide()
    public double getLongestSide() {
        double longest = 0;

        for (int i = 0; i < points.size(); i++) {
            double distance = getSideLength(i);

            if (distance > longest) {
                longest = distance;
            }
        }

        return longest;
    }
}
