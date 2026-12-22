package GreaterNumber;
import java.util.Scanner;
public class GreaterOfTwoNum {
    public static void main(String [] args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter First Integer");
        double num1=sc.nextDouble();
        System.out.println("Enter Second Integer");
        double num2=sc.nextDouble();

        if(num1 > num2){
            System.out.println(num1 + " is Greater than " +num2);
        }
        else if(num2 > num1){
            System.out.println(num2 + " is Greater than " +num1);
        }
        else{
            System.out.println(num2 + " and " +num1+" are both equal ");
        }
        sc.close();
    }
}
