import java.util.*;

public class eightscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] x = new int[n];
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            x[i] = s.nextInt();
            if (x[i] < min) min = x[i];
        }

        int originalMin = min / 2;
        for (int v : x)
            System.out.print((v - originalMin) + " ");
    }
}