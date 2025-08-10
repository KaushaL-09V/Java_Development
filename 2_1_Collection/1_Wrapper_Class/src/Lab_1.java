public class Lab_1 {
    public static void main(String[] args) {
        int x =10;          //Primitive type

        Integer obj = new Integer(x);       //Primitive -> Object type
        //Boxing


        int y = obj.intValue();     //Object type -> Primitive type
        //Unboxing


        int a = 100;
        Integer A =a;
        int b = A;


        System.out.println(y);





    }
}
