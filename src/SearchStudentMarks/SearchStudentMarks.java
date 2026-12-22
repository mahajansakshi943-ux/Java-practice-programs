package SearchStudentMarks;
import java.util.HashMap;
import java.util.Scanner;
public class SearchStudentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aarav", 88);
        students.put("Diya", 92);
        students.put("Rohan", 79);

        System.out.print("Enter student name to search: ");
        String searchName = sc.next();

        Integer marks = students.get(searchName);
        if (marks != null) {
            System.out.println(searchName + "'s marks = " + marks);
        } else {
            System.out.println("Student not found.");
        }
        sc.close();
    }
}
