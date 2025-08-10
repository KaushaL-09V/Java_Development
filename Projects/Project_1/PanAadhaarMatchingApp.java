import java.util.Scanner;

public class PanAadhaarMatchingApp {

    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        AadhaarService aadhaarService=new AadhaarService();
        PanService panService=new PanService();

        System.out.println("Enter the Aadhaar Number:");

        String aadhaarNumber=sc.nextLine();

        Aadhaar aadhaar=aadhaarService.getAdhaarByNumber(aadhaarNumber);
        Pan pan=panService.getPanByAadhaarNumber(aadhaarNumber);
        if(aadhaar!=null && pan!=null){
            System.out.println("Aadhaar Detail: " +aadhaar);
            System.out.println("Pan Detail: "+pan);
        }
        else {
            System.out.println("No match Found");
        }



    }
}
