import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class Logical_Program3 {


//    Q-3) Write a java program to read person age and person salary and print his eligibility for marriage
//    Condition: If person age less than 30 and salary greater than 1 lakh then eligible for marriage

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the person's age: ");
        int age=sc.nextInt();
        System.out.println("Enter person's salary: ");
        int salary=sc.nextInt();

        if(age<30 && salary>1_00_000){
            System.out.println("eligible for marriage");
        }
        else {
            System.out.println("sorry,better luck next time");
        }
    }




}
