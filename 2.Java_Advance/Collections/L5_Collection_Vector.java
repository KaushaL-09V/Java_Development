import java.util.Enumeration;
import java.util.Objects;
import java.util.Vector;

public class L5_Collection_Vector {
    public static void main(String[] args) {
        Vector vector=new Vector();     //Hydrogenous CLass
//        Vector<Integer> vactor=new Vector<>();
        vector.addElement(90);
        vector.addElement(10);
        vector.addElement(20);
        vector.addElement(30);
        vector.addElement(20);

        Enumeration elements=vector.elements();
        while(elements.hasMoreElements()){
//            Object o= elements.nextElement();
            Integer data=(Integer) elements.nextElement();
            System.out.println(data);
        }
    }
}
