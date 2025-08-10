//Q-8) Write a java program to find sum of digits of given number

import java.util.Scanner;
public class Logical_Program8 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the number: ");
        int num=sc.nextInt();
        int sum=0;
        while (num>0){
            int ld=num%10;
            sum+=ld;
            num=num/10;
        }
        System.out.println("sum is :"+sum);
    }
}