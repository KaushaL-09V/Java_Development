package Annotation_Demo;

public class Animal {
    public void display(){
        System.out.println("Hello");
    }
}


class Monkey extends Animal{

    @Override
    public void display() {
        System.out.println("Hi...");
    }
}