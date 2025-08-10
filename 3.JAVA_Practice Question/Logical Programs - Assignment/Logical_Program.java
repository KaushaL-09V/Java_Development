//        Q-1) Write a java program to read shoes brand name from keyboard, based on brand
//        name print brand slogan like below Nike -> Just do it
//        Adidas -> Impossible is nothing Puma -> Forever Faster
//        Reebok -> I Am What I Am



import java.util.Scanner;

public class Logical_Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);



        System.out.println("Enter the Shoes brand :");
        String brand_name = sc.next();
        if (brand_name.equalsIgnoreCase("Nike") ) {
            System.out.println("Just do it");
        } else if (brand_name.equalsIgnoreCase("Adidas") ) {
            System.out.println("Impossible is nothing");
        } else if (brand_name.equalsIgnoreCase("Puma") ) {
            System.out.println("Forever Faster");
        } else if (brand_name.equalsIgnoreCase("Reebok") ) {
            System.out.println("I Am What I Am");
        } else {
            System.out.println("This brand is made in china");
        }






//

    }
}
