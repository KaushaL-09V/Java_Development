//Q-10) Write a java program to print first 100 prime numbers

import java.util.Scanner;
public class Logical_Program10 {
    public static  boolean isprime(int n){
        if(n==0 || n==1){
            return false;
        }
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("first 100 prime numbers:");

        for(int i=1;i<=100;i++){
            if(isprime(i)){
                System.out.println(i);
            }
        }
    }
}