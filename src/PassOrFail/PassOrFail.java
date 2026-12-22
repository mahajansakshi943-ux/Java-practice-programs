package PassOrFail;
import java.util.Scanner;
public class PassOrFail {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter you marks");
        double marks=sc.nextDouble();

        if(marks >=33){
            System.out.println("You are Pass in exams");
        } else if (marks>=75) {
            System.out.println("You passed with distinction");
        }else {
            System.out.print("You are fail");
        }
        sc.close();
    }
}
