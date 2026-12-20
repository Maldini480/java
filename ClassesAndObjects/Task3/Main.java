// Task 3 - Rectangle Area
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Rectangle> rectangles = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            rectangles.add(new Rectangle(sc.nextInt(), sc.nextInt()));
        }

        for (Rectangle r : rectangles) {
            System.out.println(r.area());
        }
    }
}
