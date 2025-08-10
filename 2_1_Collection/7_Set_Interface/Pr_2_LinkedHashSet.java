import java.util.LinkedHashSet;
import java.util.Set;

public class Pr_2_LinkedHashSet {
    public static void main(String[] args) {
        Set<Integer> linkedHashMap = new LinkedHashSet<Integer>();

        linkedHashMap.add(10);
        linkedHashMap.add(20);
        linkedHashMap.add(30);
        linkedHashMap.add(40);
        linkedHashMap.add(50);

        System.out.println(linkedHashMap);
        System.out.println("LinkedHash map has follow insertion order..");
    }
}
