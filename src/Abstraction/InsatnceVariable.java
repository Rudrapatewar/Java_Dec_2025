package Abstraction;

abstract class Parent1{
    int x=10;
    abstract void fun();
}

class Child1 extends Parent1{

    void fun(){
        System.out.println(x);
    }
}
public class InsatnceVariable {

    public static void main(String[] args) {

        Parent1 obj = new Child1();
        obj.fun();
    }
}
