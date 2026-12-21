import java.util.*;

public class sevenscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = s.nextInt();
            if (!list.contains(x))
                list.add(x);
        }

        for (int x : list)
            System.out.print(x + " ");
    }
}