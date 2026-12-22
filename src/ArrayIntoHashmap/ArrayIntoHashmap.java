package ArrayIntoHashmap;
import java.util.HashMap;
public class ArrayIntoHashmap {
    public static void main(String[] args) {
        String[] names = {"Aarav", "Diya", "Rohan", "Sneha"};
        int[] marks = {88, 92, 79, 95};

        HashMap<String, Integer> studentMap = new HashMap<>();

        for (int i = 0; i < names.length; i++) {
            studentMap.put(names[i], marks[i]);
        }

        System.out.println("Converted HashMap: " + studentMap);
    }
}
