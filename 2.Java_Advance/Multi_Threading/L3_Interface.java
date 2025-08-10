package Multi_Threading;

interface Demo{
    int a=10;           //public,static & final
    void Display();             //Public,Abstract

}

class Test implements Demo{
    @Override
    public void Display() {
        System.out.println("Interface Display Method Implements");
    }
}

public class L3_Interface {

    public static void main(String[] args) {
        Test t=new Test();
        t.Display();
    }
}
