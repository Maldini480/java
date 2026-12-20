// Task 9 - Employee Salary
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Employee> employees = new ArrayList<>();
        long total = 0;
        for (int i = 0; i < n; i++) {
            Employee e = new Employee(sc.next(), sc.nextInt());
            employees.add(e);
            total += e.getSalary();
        }

        double average = (double) total / n;

        for (Employee e : employees) {
            if (e.getSalary() > average) {
                System.out.println(e.getName());
            }
        }
    }
}
