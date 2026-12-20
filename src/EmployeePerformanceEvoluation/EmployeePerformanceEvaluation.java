package EmployeePerformanceEvoluation;
import java.util.Scanner;
public class EmployeePerformanceEvaluation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter performance score (0-100): ");
        int score = sc.nextInt();

        if (score < 0 || score > 100) {
            System.out.println("Invalid score. Please enter a value between 0 and 100.");
        } else if (score >= 90) {
            System.out.println("Rating: Excellent");
        } else if (score >= 75) {
            System.out.println("Rating: Very Good");
        } else if (score >= 60) {
            System.out.println("Rating: Good");
        } else if (score >= 40) {
            System.out.println("Rating: Average");
        } else {
            System.out.println("Rating: Needs Improvement");
        }
        sc.close();
    }
}
