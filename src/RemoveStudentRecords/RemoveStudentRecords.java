package RemoveStudentRecords;
import java.util.HashMap;
import java.util.Scanner;
public class RemoveStudentRecords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aarav", 88);
        students.put("Diya", 92);
        students.put("Rohan", 79);

        System.out.println("Before removal: " + students);

        System.out.print("Enter student name to remove: ");
        String name = sc.next();

        if (students.remove(name) != null) {
            System.out.println(name + " removed successfully.");
            System.out.println("Remaining records: " + students);
        } else {
            System.out.println("Student not found.");
        }
        sc.close();
    }
}
