
//Type of variable

// 1. instance: It can use in another method
//                :We can use gloabally
//local: It can not use globlly only Locally ,not use in another method
//static:

class demo{
    int a=10;                   //instance variable used in any method
    void print(){
        System.out.println(a);
    }
    void out(){
        System.out.println(a);
    }
    void locally(){
        int b=10;
        System.out.println(b);
    }
}

public class TypeOfVariable {
    public static void main(String[] args) {
        demo dm=new demo();
        dm.print();
        dm.out();
        dm.locally();
    }
}
