
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class MyApplication {

    public static void main(String[] args) throws FileNotFoundException {

        // create Shape object
        Shape shape = new Shape();

        // read coordinates from file
        File file = new File("source.txt");
        Scanner scanner = new Scanner(file);

        // read points
        while (scanner.hasNext()) {
            String line = scanner.next();

            String[] coordinates = line.split(",");

            double x = Double.parseDouble(coordinates[0]);
            double y = Double.parseDouble(coordinates[1]);

            // create Point object
            Point point = new Point(x, y);

            // add point to Shape
            shape.addPoint(point);
        }

        scanner.close();

        // print results
        System.out.println("Perimeter: " + shape.calculatePerimeter());
        System.out.println("Average side: " + shape.getAverageSide());
        System.out.println("Longest side: " + shape.getLongestSide());
    }
}
