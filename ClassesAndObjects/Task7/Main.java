// Task 7 - Student Exam Records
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
            int math = sc.nextInt();
            int physics = sc.nextInt();
            int chemistry = sc.nextInt();
            students.add(new Student(name, math, physics, chemistry));
        }

        for (Student s : students) {
            if (s.hasPassed()) {
                System.out.println(s.getName() + " " + s.average());
            }
        }
    }
}
