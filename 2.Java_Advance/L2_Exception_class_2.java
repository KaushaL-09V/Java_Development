public class L2_Exception_class_2 {
    public static void main(String[] args) {
        try{
            System.out.println(10/0);
            throw new ArithmeticException("Request fail due to tech error");
        }
        catch(ArithmeticException e){
//            e.printStackTrace();
            System.out.println(e.getMessage());     //detailed message
        }
    }
}
