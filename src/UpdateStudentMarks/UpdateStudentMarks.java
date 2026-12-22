package UpdateStudentMarks;
import java.util.HashMap;
import java.util.Scanner;
public class UpdateStudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aarav", 88);
        students.put("Diya", 92);
        students.put("Rohan", 79);

        System.out.println("Before update: " + students);

        System.out.print("Enter student name to update: ");
        String name = sc.next();

        if (students.containsKey(name)) {
            System.out.print("Enter new marks: ");
            int newMarks = sc.nextInt();
            students.put(name, newMarks); // put() overwrites the existing value
            System.out.println("Updated records: " + students);
        } else {
            System.out.println("Student not found.");
        }
        sc.close();
    }
}
