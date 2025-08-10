


//final:keyword(modifier) use in method ,variable and classe
//        :final variable-->we cant modify
//         :final method-->we can access & override but can't modify
//          :final class-->we access & extends but we can't modify
//Abtract class:it can have abstract and non abstract method

//Abstract method:Declare with out body with in

final class finalTest{
    final void m1(){
        System.out.println("Hello");
    }
}
//class finalDemo extends finalTest{
//    @override
//    public void m1(){
//        int a=10;
//        System.out.println(a);
//    }
//}
public class Abstract_Class {
    public static void main(String[] args) {

//        -------------Final----------------------
         finalTest ft=new finalTest();
         ft.m1();
//         finalDemo fd=new finalDemo();
//         fd.m1();

//        final int b=10;

//        System.out.println(b);
        //b=29;                           cannot assign a value to final variable b
        //System.out.println(b);
    }
}
