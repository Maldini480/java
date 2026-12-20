// Task 1 - Student Grades
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        List<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            String surname = sc.next();
            int grade = sc.nextInt();
            students.add(new Student(name, surname, grade));
        }

        for (Student s : students) {
            if (s.getGrade() > 75) {
                System.out.println(s);
            }
        }
    }
}
