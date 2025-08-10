//Q-7) Write a java program to find sum of 1 - 100 numbers

import java.util.Scanner;
public class Logical_Program7 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int sum=0;
        for(int i=1;i<=100;i++){
            sum+=i;
        }
        System.out.println(sum);
    }
}