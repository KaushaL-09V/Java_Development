import java.util.function.Predicate;

public class Pr_2_LengthGreaterThan5 {
    public static void main(String[] args) {
        Predicate<String> p = s-> (s.length()>5);

        System.out.println(p.test("kasuhal"));
    }
}
