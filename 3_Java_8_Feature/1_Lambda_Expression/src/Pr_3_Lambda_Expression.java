interface Calc{
    void add(int a,int b);
}

//----------Lambda expression with return type-------
interface Calc2{
    int add(int a,int b);
}

public class Pr_3_Lambda_Expression {
    public static void main(String[] args) {
        Calc obj = (a,b)-> System.out.println(a+b);
        obj.add(2,5);

        Calc2 obj2 = (a,b)->a+b;
        System.out.println(obj2.add(2,3));
        System.out.println(obj2.add(2,6));
    }
}
