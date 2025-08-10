public class L2_Exception_Class_1 {
    public static void main(String[] args) throws Exception{
        int arr[]=new int[5];
        int res;

        for(int i=0;i<arr.length;i++){
            arr[i]=i;
        }
        try {
            res = arr[1] / 0;
        }catch(ArithmeticException e){
            res=100;
            throw new Exception();
        }
        System.out.println(res);
    }
}
