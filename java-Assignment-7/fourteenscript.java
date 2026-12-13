import java.util.*;

public class fourteenscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < n; i++)
            list.add(s.next());

        Collections.sort(list);
        for (String w : list)
            System.out.println(w);
    }
}