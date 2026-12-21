import java.util.*;

public class thirteenscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = s.nextInt();
            if (x % 2 != 0) odd.add(x);
            else even.add(x);
        }

        Collections.sort(odd);
        Collections.sort(even, Collections.reverseOrder());

        for (int v : odd) System.out.print(v + " ");
        for (int v : even) System.out.print(v + " ");
    }
}