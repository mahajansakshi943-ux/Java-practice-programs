package StoreStudentNamesAndMarks;
import java.util.HashMap;
import java.util.Scanner;
public class StoreStudentNamesAndMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.next();
            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            students.put(name, marks);
        }

        System.out.println("Stored Records: " + students);
        sc.close();
    }
}
