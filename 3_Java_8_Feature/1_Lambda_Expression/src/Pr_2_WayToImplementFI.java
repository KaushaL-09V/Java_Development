//----------------------Lambda Expression------------------
//******Simplest form of functional interface implementation********

/*
    -->****3 Ways to implement the Functional interface****
    --> 1.Through Class
        2.Through anonymous class
        3.Through lambda expression
 */

//-----------1.Through Class--------------
@FunctionalInterface
interface First {
    void run();
}
class First1 implements First{

    @Override
    public void run() {
        System.out.println("Run...........");
    }
}


//---------- 2.Through anonymous class------------
@FunctionalInterface
interface Second{
    void go();
}

//----------3.Through lambda expression-----------
@FunctionalInterface
interface Three{
    void walk();
}
@FunctionalInterface
interface Four{
    int sum(int a,int b);
}



public class Pr_2_WayToImplementFI {
    public static void main(String[] args) {
        First obj = new First1();
        obj.run();


        Second obj2 = new Second() {
            @Override
            public void go() {
                System.out.println("GO.....");
            }
        };
        obj2.go();


        Three obj3 = () -> System.out.println("Walkinggg.....");
        obj3.walk();

        Four obj4 = (a, b) -> {
            return a + b;
        };
        System.out.println(obj4.sum(2,3));;



        /*
        In java8 Java compiler analyse the arguments type on basis of condition
        In method calling passing value is Automatically analyse Arguments types
         */

    }
}
