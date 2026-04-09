package Abstraction;
abstract class Parent{
    Parent(){
        System.out.println("Parent con");
    }

    void career(){
        System.out.println("Engg , doctor ");
    }

    abstract void marry();
}

class Child extends Parent{

    @Override
    void marry() {
        System.out.println("abc");
    }
}
public class IntroToAbstraction {

    public static void main(String[] args) {
        Child obj = new Child();
        obj.marry();
        obj.career();
    }

}
