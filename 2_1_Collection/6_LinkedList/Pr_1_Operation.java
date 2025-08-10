import java.util.LinkedList;

public class Pr_1_Operation {
    public static void main(String[] args) {

        LinkedList<String> linkedList = new LinkedList<String>();
        linkedList.add("Apple");
        linkedList.add("Banana");
        linkedList.add("Orange");
        linkedList.add("Mango");
        linkedList.add("Graphs");

        System.out.println(linkedList);


        //----------------get---------------
        System.out.println(linkedList.getFirst());
        System.out.println(linkedList.getLast());

        System.out.println(linkedList.get(3));

        //------------Contain----------------
        System.out.println(linkedList.contains("Banana"));

        //--------------Remove--------------
        System.out.println(linkedList.remove());   //Apple
        System.out.println(linkedList.removeFirst());   //Banana
        System.out.println(linkedList.removeLast());    //Graphs

        System.out.println(linkedList);

        //----------isEmpty---------------
        System.out.println(linkedList.isEmpty());

        //----------Clear-----------
        linkedList.clear();

        System.out.println(linkedList);


    }
}
