import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class Pr_3_TreeSet {
    public static void main(String[] args) {

        Set<Integer> treeset = new TreeSet<>();
        treeset.add(10);
        treeset.add(50);
        treeset.add(30);
        treeset.add(60);
        treeset.add(20);

        System.out.println(treeset);
        System.out.println("TreeSet follow the Sorting order");

    }
}
