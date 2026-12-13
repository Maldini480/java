import java.util.*;

public class elevenscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        String[] parts = s.nextLine().trim().split("\\s+");
        int[] x = new int[parts.length];

        for (int i = 0; i < parts.length; i++)
            x[i] = Integer.parseInt(parts[i]);

        Arrays.sort(x);
        for (int v : x)
            System.out.print(v + " ");
    }
}