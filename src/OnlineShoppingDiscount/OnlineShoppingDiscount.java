package OnlineShoppingDiscount;
import java.util.Scanner;
public class OnlineShoppingDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total bill amount (₹): ");
        double bill = sc.nextDouble();
        double discountPercent = 0;

        if (bill < 1000) {
            discountPercent = 0;
        } else if (bill <= 4999) {
            discountPercent = 5;
        } else if (bill <= 9999) {
            discountPercent = 10;
        } else {
            discountPercent = 15;
        }

        double discountAmount = (bill * discountPercent) / 100;
        double finalAmount = bill - discountAmount;

        System.out.println("Discount applied: " + discountPercent + "% (₹" + discountAmount + ")");
        System.out.println("Final payable amount: ₹" + finalAmount);
        sc.close();
    }
}

