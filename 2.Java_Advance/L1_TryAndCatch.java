public class L1_TryAndCatch {
    public static void main(String[] args) {
        System.out.println("Before try");

        try{
            System.out.println("Before risky code");
//            System.out.println(10/0);
            System.out.println("After risky code");
        }catch(ArithmeticException e){
            System.out.println("In catch block");
            System.out.println("10/0 is not possible");
            System.out.println("After catch block");
        }
        System.out.println("After try and catch block");
    }
}
