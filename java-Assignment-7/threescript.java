import java.util.*;

public class threescript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int m = s.nextInt();

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n + m; i++)
            list.add(s.nextInt());

        for (int x : list)
            System.out.print(x + " ");
    }
}