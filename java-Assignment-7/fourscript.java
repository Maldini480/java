import java.util.*;

public class fourscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int count = 0;
        double sum = 0;

        for (int i = 0; i < n; i++) {
            double x = s.nextDouble();
            if (x < 0) {
                count++;
                sum += x;
            }
        }

        System.out.printf("%d %.2f", count, sum);
    }
}