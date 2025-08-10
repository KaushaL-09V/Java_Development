//Q-9) Write a java program to check given number is Armstrong number or not

import java.util.Scanner;
public class Logical_Program9 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number to check Armstrong number or not");
         int num=sc.nextInt();

        int newnum=num;
        int count=0;
        while(newnum>0){
            count++;
            newnum/=10;
        }
        int sum=0;
        while(num>0){
            int ld=num%10;
            sum=sum+(int)(Math.pow(ld,count));
            num=num/10;
        }
        if(num==sum){
            System.out.println("Number is armstrong number");
        }
        else {
            System.out.println("Number is not armstrong number");

        }
    }
}
