//Functional interface implements only one abstract method with @FunctionInterface annotation

@FunctionalInterface
interface Test{
    void m1();
}
class Demo implements Test{

    @Override
    public void m1() {
        System.out.println("Hello in m1");
    }
}

public class Pr_1_Functional_Interface {
    public static void main(String[] args) {
        Demo f1 = new Demo();
        f1.m1();
    }
}
