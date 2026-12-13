import java.util.*;

public class firstscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = s.nextInt();
            list.add(x < 0 ? 0 : x);
        }

        for (int x : list)
            System.out.print(x + " ");
    }
}