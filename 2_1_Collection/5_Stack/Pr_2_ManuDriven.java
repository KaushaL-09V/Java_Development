import java.util.Scanner;
import java.util.Stack;

public class Pr_2_ManuDriven {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Stack<Integer> stack = new Stack<Integer>();

        while(true){
            System.out.println("-------------------------------------");
            System.out.println("1.PUSH\n2.POP\n3.PEEK\n4.DISPLAY\n5.EXIT");
            System.out.println("Enter Your choice: ");
            switch (scanner.nextInt()){
                case 1:{
                    System.out.println("Enter the element want to push:");
                    stack.push(scanner.nextInt());
                    System.out.println("Element pushed");
                    break;
                }
                case 2:{
                    if (stack.isEmpty()){
                        System.out.println("Stack is empty bro....");
                    }
                    else{
                        System.out.println("Pop operation...");
                        stack.pop();
                        System.out.println("Element Pop");
                    }
                    break;
                }
                case 3:{
                    System.out.println("Top of the element:"+stack.peek());
                    break;
                }
                case 4:{
                    System.out.println("Displaying the elements ");
                    System.out.println(stack);
                    break;
                }
                case 5:{
                    System.out.println("Thank you bro ......");
                    System.out.println("Its Been a long day without you, my friend");
                    System.out.println("And I'LL tell you all about it when i see you again...😗😥😖😭😭😩");
                    System.exit(1);
                    break;
                }
            }
        }

    }
}
