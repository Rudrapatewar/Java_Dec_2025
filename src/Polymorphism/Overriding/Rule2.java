//Rule 2: Method Signature must be same
package Polymorphism.Overriding;

class Parent2{
    void fun(){
        System.out.println("in parent 2");
    }
}

class Child2 extends Parent2{
    void fun(int x){
        System.out.println("child fun");
    }
}
public class Rule2 {
    public static void main(String[] args) {
        Parent2 obj = new Child2();
        obj.fun();
        //obj.fun(10);  => error
    }


}
