import java.util.*;

public class tenscript {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        ArrayList<String> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String w = s.next();
            if (w.length() >= 4)
                list.add(w);
        }

        Collections.sort(list);
        for (String w : list)
            System.out.print(w + " ");
    }
}