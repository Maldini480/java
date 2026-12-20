// Task 2 - Point Distance
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
        Point p2 = new Point(sc.nextDouble(), sc.nextDouble());

        System.out.println(String.format(Locale.US, "%.2f", p1.distance(p2)));
    }
}
