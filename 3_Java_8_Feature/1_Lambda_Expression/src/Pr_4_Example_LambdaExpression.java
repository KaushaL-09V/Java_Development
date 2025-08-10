import org.w3c.dom.ls.LSOutput;
@FunctionalInterface
interface Intra{
    void m1();
}

class First2{
    int a = 100;
    public void show(){
        Intra obj = ()-> System.out.println(this.a);
        obj.m1();

    }

}
public class Pr_4_Example_LambdaExpression {
    public static void main(String[] args) {

    }
}
