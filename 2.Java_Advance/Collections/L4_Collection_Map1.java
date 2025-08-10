import java.util.HashMap;
import java.util.Map;

public class L4_Collection_Map1 {
    public static void main(String[] args) {
        Map<String,Integer> map=new HashMap<>();
        map.put("one",1);
        map.put("two",2);
        map.put("three",3);
        map.put("one",11);      //1-->11

        System.out.println(map);

    }
}
