import java.util.*;

public class secondscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            String w = s.next();
            if (w.charAt(0) == 'A')
                count++;
        }

        System.out.println(count);
    }
}