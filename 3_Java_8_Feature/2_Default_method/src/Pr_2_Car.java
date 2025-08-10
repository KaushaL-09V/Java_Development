import com.sun.security.jgss.GSSUtil;
import org.w3c.dom.ls.LSOutput;

interface Vehicle {
    default String airBags(){
        return "Have 2 air Bags";
    }
    default String alarmsOn(){
        return "at speed of 100";
    }

}
class Alto implements Vehicle{
    public int maxSpeed(){
        return 150;
    }
}
class Swift implements Vehicle{
    public int maxSpeed(){
        return 200;
    }
}


public class Pr_2_Car implements Vehicle {

    public static void main(String[] args) {
        Alto a1 = new Alto();
        Swift s1 = new Swift();
        System.out.println(s1.airBags());


        Pr_2_Car pr2 = new Pr_2_Car();
        System.out.println(pr2.airBags());


    }

    @Override
    public String airBags() {
        return "minimum one airbag";
    }
}
