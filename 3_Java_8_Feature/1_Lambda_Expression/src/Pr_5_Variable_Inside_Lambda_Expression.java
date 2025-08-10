interface Inter{
    void m1();
}
class A{
    int x=100;              //Global Variable
    public void show(){
        int x=1000;         //Local Variable
//        Inter I1 = () -> System.out.println(x);     //Directly it will map the local variable
        Inter I1 = () -> {
            System.out.println(this.x);
            System.out.println(x);

//            x=999;//We can't declare bcz local variable referenced from lambda exp are implicitly final
        };
        I1.m1();
    }
}

public class Pr_5_Variable_Inside_Lambda_Expression {
    public static void main(String[] args) {
        A a = new A();
        a.show();
    }
}
