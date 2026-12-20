// Task 4 - Temperature Records
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Temperature> records = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            Temperature t = new Temperature(sc.next(), sc.nextInt());
            records.add(t);
            if (t.getTemperature() > max) {
                max = t.getTemperature();
            }
        }

        // print every city that has the highest temperature
        for (Temperature t : records) {
            if (t.getTemperature() == max) {
                System.out.println(t);
            }
        }
    }
}
