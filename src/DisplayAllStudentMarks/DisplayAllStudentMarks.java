package DisplayAllStudentMarks;
import java.util.HashMap;
public class DisplayAllStudentMarks {
    public static void main(String[] args) {
        HashMap<String, Integer> students = new HashMap<>();
        students.put("Aarav", 88);
        students.put("Diya", 92);
        students.put("Rohan", 79);
        students.put("Sneha", 95);

        System.out.println("Student Records:");
        for (String name : students.keySet()) {
            System.out.println("Name: " + name + " | Marks: " + students.get(name));
        }
    }
}
