import java.util.*;

public class fivescript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] x = new int[n];

        for (int i = 0; i < n; i++)
            x[i] = s.nextInt();

        if (n > 0) {
            int last = x[n - 1];
            for (int i = n - 1; i > 0; i--)
                x[i] = x[i - 1];
            x[0] = last;
        }

        for (int v : x)
            System.out.print(v + " ");
    }
}