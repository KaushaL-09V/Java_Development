import java.util.Scanner;
public class Logical_Program5 {
//    Q-5) Write a java program to print mathematical table of given number

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);


        System.out.println("Enter the number whose table you want: ");
        int n=sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(n +"x"+ i+"="+n*i);
        }
    }
}
