// Task 11 - Date Class
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. valid and invalid dates
        System.out.println("--- Creating dates ---");
        Date d1 = new Date(15, 8, 2023);
        Date d2 = new Date(29, 2, 2024);   // leap year -> valid
        Date d3 = new Date(29, 2, 2023);   // not a leap year -> invalid
        Date d4 = new Date(31, 4, 2023);   // April has 30 days -> invalid
        Date d5 = new Date(1, 13, 2023);   // month 13 -> invalid

        Date[] all = {d1, d2, d3, d4, d5};
        for (Date d : all) {
            System.out.println(d + " -> valid: " + d.isValidDate());
        }

        // 2. updating a date
        System.out.println("\n--- Updating ---");
        d1.updateDate(1, 1, 2023);
        System.out.print("d1 after valid update: ");
        d1.printDate();
        d1.updateDate(30, 2, 2023);
        System.out.print("d1 after invalid update (unchanged): ");
        d1.printDate();

        // 3. day of week
        System.out.println("\n--- Day of week ---");
        System.out.println(d1 + " is a " + d1.getDayOfWeek());
        System.out.println(d2 + " is a " + d2.getDayOfWeek());
        try {
            System.out.println(d3.getDayOfWeek());
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 4. difference between two dates
        System.out.println("\n--- Difference ---");
        Date a = new Date(1, 1, 2023);
        Date b = new Date(1, 1, 2024);
        System.out.println("Between " + a + " and " + b + ": " + a.calculateDifference(b) + " days");
        System.out.println("Between " + d1 + " and " + d2 + ": " + d1.calculateDifference(d2) + " days");
        try {
            a.calculateDifference(d4);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // 5. sorting with Collections.sort()
        System.out.println("\n--- Sorting ---");
        List<Date> dates = new ArrayList<>();
        dates.add(new Date(15, 8, 2023));
        dates.add(new Date(3, 2, 2021));
        dates.add(new Date(20, 8, 2023));
        dates.add(new Date(1, 1, 2024));
        dates.add(new Date(25, 12, 2021));
        dates.add(new Date(10, 2, 2021));

        Collections.sort(dates);
        for (Date d : dates) {
            d.printDate();
        }
    }
}
