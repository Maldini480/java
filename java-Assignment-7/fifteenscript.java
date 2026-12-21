import java.util.*;

public class fifteenscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        long[][] p = new long[n][2];

        for (int i = 0; i < n; i++) {
            p[i][0] = s.nextLong();
            p[i][1] = i + 1;
        }

        Arrays.sort(p, (a, b) -> Long.compare(a[0], b[0]));

        long min = Long.MAX_VALUE;
        long ai = 0, bi = 0;

        for (int i = 1; i < n; i++) {
            long d = p[i][0] - p[i - 1][0];
            if (d < min) {
                min = d;
                ai = p[i - 1][1];
                bi = p[i][1];
            }
        }

        System.out.println(min);
        System.out.println(Math.min(ai, bi) + " " + Math.max(ai, bi));
    }
}