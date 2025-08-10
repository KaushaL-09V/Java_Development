import java.util.HashMap;
import java.util.Map;

public class AadhaarService {

    private static Map<String,Aadhaar> aadhaarMap=new HashMap<>();

    //If Constructor or Static
    static {
        aadhaarMap.put("123456789",new Aadhaar("123456789","Krishna","Bhagat","Ahmedabad"));
        aadhaarMap.put("123456782",new Aadhaar("123456782","Chetan","Mukesh","Delhi"));
        aadhaarMap.put("123456234",new Aadhaar("123456234","Ayaz","Abdullah","Hydrabad"));
        aadhaarMap.put("123456783",new Aadhaar("123456783","George","Champion","Kanpur"));
        System.out.println();
    }

    public Aadhaar getAdhaarByNumber(String aadhaarNumber){
        return aadhaarMap.get(aadhaarNumber);
    }

}