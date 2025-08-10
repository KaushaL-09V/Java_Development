//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        MySingleton mySingleton = new MySingleton();
//        mySingleton.m1();


        MySingleton instance1 = MySingleton.getInstance();
        MySingleton instance2 = MySingleton.getInstance();
        MySingleton instance3 = MySingleton.getInstance();
        MySingleton instance4 = MySingleton.getInstance();

        System.out.println(instance1);
        System.out.println(instance2);
    }
}