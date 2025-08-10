import java.util.Enumeration;
import java.util.Vector;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Vector<Integer> v1 = new Vector<>();
        for (int i = 0; i < 5; i++) {
            v1.add(i);
        }

        System.out.println(v1);
        Enumeration<Integer> en = v1.elements();
        while (en.hasMoreElements()){
            System.out.println(en.nextElement());
        }


    }
}