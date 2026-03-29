package Inheritance;

interface  A{
    default void show(){
        System.out.println("A");
    }
}
interface B {
    default void show(){
        System.out.println("B");
    }
}

public class MultipleInheritance implements A,B {

    public void show(){
        A.super.show();
    }
    public static void main(String[] args) {
        MultipleInheritance obj = new MultipleInheritance();
        obj.show();
    }
}
