import java.util.*;

public class ninescript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        while (true) {
            int x = s.nextInt();
            if (x == 0) break;
            if (x > 0) list.add(x);
        }

        for (int i = list.size() - 1; i >= 0; i--)
            System.out.print(list.get(i) + " ");
    }
}