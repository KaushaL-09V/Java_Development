//Typecasting:Converting one data type to another data type
//Widening:Lower to higher(Data not loase)
//nerrowing:Higher to lower(Data lose)



public class typeCasting {
    public static void main(String[] args) {
        int a=10;
        System.out.println(a);

//    ---------Widening--------
        int b=10;
        System.out.println(((Object)b).getClass().getName());
        int intValue = 10;
        System.out.println("Datatype of intValue: " + ((Object) intValue).getClass().getName());
        float f=10.3f;
        System.out.println(((Object)f).getClass().getName());
    }
}
