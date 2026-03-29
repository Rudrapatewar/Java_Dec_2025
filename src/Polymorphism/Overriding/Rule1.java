// 2 classes madhe pahije => parent child relation
package Polymorphism.Overriding;

class Parent1{
    void fun(){
        System.out.println("in parent 1");
    }
}

class Child1 extends Parent1{

    void fun(){
        System.out.println("IN child 1");
    }
}
public class Rule1 {
    public static void main(String[] args) {

        Parent1 obj = new Child1(); // if there is parent ref and child obj then we can call only parent methods
        obj.fun();                      // if we call the methods in child that are not present in parent then it will give Error : Can not find symbol
    }
}
