package ATMWithdrawal;
import java.util.Scanner;
public class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Predefined account details
        int correctPin = 1234;
        double balance = 10000.0;

        System.out.print("Enter your 4-digit PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == correctPin) {
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            if (amount > 0) {
                if (amount <= balance) {
                    balance -= amount;
                    System.out.println("Withdrawal successful!");
                    System.out.println("Remaining balance: ₹" + balance);
                } else {
                    System.out.println("Insufficient balance.");
                }
            } else {
                System.out.println("Invalid amount. Please enter a positive value.");
            }
        } else {
            System.out.println("Incorrect PIN. Access denied.");
        }

        sc.close();
    }
}
