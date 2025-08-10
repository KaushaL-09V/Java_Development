import java.util.*;

public class Prog_4_ManuDriven {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        ArrayList<Integer> list1 = new ArrayList<Integer>();

        while (true){
            System.out.println("1.Append");
            System.out.println("2.Insert");
            System.out.println("3.Replace");
            System.out.println("4.Remove");
            System.out.println("5.Display");
            System.out.println("6.Sort");
            System.out.println("7.Reverse");
            System.out.println("8.Quit");

            System.out.println("Enter above one choice : ");
            int choice = scanner.nextInt();

            switch (choice){

                case 1:{
                    System.out.println("Enter the element to append : ");
                    list1.add(scanner.nextInt());
                    System.out.println("Element added....");
                    break;
                }
                case 2:{
                    System.out.println("Enter the index : ");
                    int index = scanner.nextInt();

                    if (index>0 || index<list1.size()){
                        System.out.println("Enter the element:");
                        list1.add(index,scanner.nextInt());
                        System.out.println("Element inserted...");
                    }
                    else{
                        System.out.println("Invalid index...");
                    }
                    break;
                }
                case 3:{
                    System.out.println("Enter the Element : ");
                    int Element = scanner.nextInt();

                    if (list1.contains(Element)){
                        int index = list1.indexOf(Element);
                        System.out.println(index);
                        System.out.println("Enter the new element to replcae: ");
                        list1.set(index, scanner.nextInt());
                        System.out.println("Element replaced....");
                    }
                    else {
                        System.out.println("element doesn't exist...");
                    }
                    break;
                }
                case 4:{
                    System.out.println("Enter the index for remove: ");
                    int index = scanner.nextInt();

                    if (index>0 || index<list1.size()){

                        list1.remove(index);
                        System.out.println("Element Removed...");
                    }
                    else{
                        System.out.println("Invalid index...");
                    }
                    break;
                }
                case 5:{
                    System.out.println("Displaying list.....");
                    for(Integer x:list1){
                        System.out.print(x+"\t");
                    }
                    System.out.println();
                    break;
                }
                case 6:{
                    System.out.println("Sorting.......");
                    Collections.sort(list1);
                    for(Integer x:list1){
                        System.out.print(x+"\t");
                    }
                    break;
                }
                case 7:{
                    System.out.println("Reverse.....");
                    Collections.reverse(list1);
                    for(Integer x:list1){
                        System.out.print(x+"\t");
                    }
                    break;
                }
                case 8:{

                    System.out.println("..............Thank you.................");
                    System.exit(1);
                }
            }
        }


    }
}
