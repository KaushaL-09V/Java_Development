import java.util.function.Predicate;

public class Pr_3_Predicate_Joining {
    public static void main(String[] args) {

        int x[] = {1,2,3,4,5,6,7};

        Predicate<Integer> p = (I) -> (I%2==0);
        Predicate<Integer> q = (I) ->(I>5);

        System.out.println("Print all even number ");
        m1(p,x);

        System.out.println("Print all number Which is greater than five");
        m1(q,x);

        System.out.println("All even number grater than five");
        m1(p.and(q),x);

        System.out.println("All odd numbers");
        m1(p.negate(),x);

        System.out.println("All even number or Grater than five number");
        m1(p.or(q),x);

    }

    public static void m1(Predicate<Integer> p,int x[]){
        for(int i:x){
            if(p.test(i)){
                System.out.println(i);
            }
        }

    }
}
