
//This key word refer to the current object

import org.w3c.dom.ls.LSOutput;

class animal{
    String name="Doggy";
}
class dog extends animal{
    String name="jipsi";
    void print(){
        System.out.println(this.name);
        System.out.println(super.name);
        System.out.println(name);
    }

}

public class This_keyword {
    public static void main(String[] args) {
        dog dg=new dog();
        dg.print();
    }
}


//Wher will be use in this() and super()