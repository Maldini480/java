// Task 6 - Circle Properties
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Circle> circles = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            circles.add(new Circle(sc.nextDouble()));
        }

        for (Circle c : circles) {
            System.out.println(String.format(Locale.US, "%.2f %.2f", c.area(), c.circumference()));
        }
    }
}
