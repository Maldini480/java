import java.util.*;

public class sixscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] x = new int[n];

        for (int i = 0; i < n; i++)
            x[i] = s.nextInt();

        for (int i = n - 1; i >= 0; i--)
            System.out.print(x[i] + " ");
    }
}