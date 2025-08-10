interface I{
    default void m1(){
        System.out.println("Hello m1 from I");
    }
}
interface J{
    default void m1(){
        System.out.println("Hello m1 from J");
    }
}


public class Pr_1_Intro_DefaultMethod implements I,J{
    public static void main(String[] args) {
        Pr_1_Intro_DefaultMethod obj = new Pr_1_Intro_DefaultMethod();
        obj.m1();   //If no method in percent class then interface default method implementing i
    }

    @Override
    public void m1() {
        I.super.m1();
    }
//    @Override
//    public void m1() {
//        System.out.println("Hello m1 from child class");
//    }


    /*
    If two interface contain same method then.....
     */
}
