import java.util.function.Predicate;

public class Pr_1_GreaterThan50 {
    public static void main(String[] args) {
        Predicate<Integer> p = (I) -> (I>50);

        System.out.println(p.test(100));


    }
}
