import java.util.HashMap;
import java.util.Map;

public class PanService {

    private static Map<String,Pan> panMap = new HashMap<>();

    static {
        panMap.put("EDWARK1283",new Pan("EDWARK1283","123456789","HDFC BANK","Stock,ELSS,F.D"));
        panMap.put("EDWARD1234",new Pan("EDWARD1234","123456782","YES BANK","Stock,F.D"));
        panMap.put("ElXABC1223",new Pan("ElXABC1223","123456234","State BANK","Scam"));
        panMap.put("ElBBBC1223",new Pan("ElBBBC1223","123456783","BOB","F.D"));
    }

    public Pan getPanByAadhaarNumber(String aadhaarNumber){
        for(Pan pan: panMap.values()) {
            if (pan.getAadhaarNumber().equals(aadhaarNumber)) {
                return pan;
            }
        }
        return null;
    }
}
