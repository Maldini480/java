// Task 10 - Library Book
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        List<Book> books = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            // a line looks like: <title (may contain spaces)> <author> <year>
            String[] parts = sc.nextLine().trim().split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            StringBuilder title = new StringBuilder();
            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) {
                    title.append(" ");
                }
                title.append(parts[j]);
            }

            books.add(new Book(title.toString(), author, year));
        }

        for (Book b : books) {
            if (b.getYear() > 2000) {
                System.out.println(b);
            }
        }
    }
}
