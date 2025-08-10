import java.util.*;

public class Pr_4_RemoveDuplicate_From_ArrayList {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<Integer>();
        for (int i = 0; i <= 5; i++) {
            list.add(i*10);
            list.add(i*10);
        }
        System.out.println(list);

        Set<Integer> set = new HashSet<Integer>(list);
        System.out.println(set);
    }
}
