//        Q-2) Write a java program to read person basic salary and calculate Provident Fund
////        amount from the basic salary Formula: Provident Fund is 12 % of Basic Salary
import java.util.Scanner;
public class Logical_Program2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter salary:");
        int salary=sc.nextInt();
        float pro_fund=(salary*0.12f);
        System.out.println("Provident Fund of Basic Salary is: "+pro_fund);
    }
}
