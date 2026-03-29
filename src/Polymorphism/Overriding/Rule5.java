//Rule 5 : If the method in Parent is private then we can not access it
package Polymorphism.Overriding;
class Parent5{
    private void fun(){
        System.out.println("Parent-fun");
    }
}
class Child5 extends Parent5{

    void fun(){
        System.out.println("in child");
    }
}

public class Rule5 {
    public static void main(String[] args) {
        Parent5 obj = new Child5();
//        obj.fun(); // fun has private access
    }
}
