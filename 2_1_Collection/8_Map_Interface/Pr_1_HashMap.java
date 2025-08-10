import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Pr_1_HashMap {
    public static void main(String[] args) {

//        HashMap<Integer,String> map = new HashMap<Integer,String>();
        Map<Integer,String> map = new TreeMap<Integer,String>();
        map.put(10,"Ten");
        map.put(2,"Two");
        map.put(3,"Three");
        map.put(5,"Five");
        map.put(10,"Ten");

        System.out.println(map);
    }
}

/*
Map---------|------->HashMap  (Doesn't Maintain insertion Order)
            |------->LinkedHashMap (Maintain Insertion Order)
                    |
                    |
                    |---->Only one Null Key

            |------>TreeMap (Maintain Sorted Order)
            |------>HashTable (Maintain Sorted Order)
                    |
                    |
                    |---->No Null key
 */
