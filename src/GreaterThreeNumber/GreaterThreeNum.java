package GreaterThreeNumber;
import java.util.Scanner;
public class GreaterThreeNum {public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter three numbers: ");
    double a = sc.nextDouble();
    double b = sc.nextDouble();
    double c = sc.nextDouble();

    if (a >= b && a >= c) {
        System.out.println(a + " is the greatest.");
    } else if (b >= a && b >= c) {
        System.out.println(b + " is the greatest.");
    } else {
        System.out.println(c + " is the greatest.");
    }
    sc.close();
}
}
