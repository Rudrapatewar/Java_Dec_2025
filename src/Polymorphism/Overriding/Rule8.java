//Rule 8 : in method hiding if parent and child have same static method then it does not allow in ovridim
package Polymorphism.Overriding;

class Parent8{
    static void fun(){
        System.out.println("In parent fun");
    }
}
class Child8 extends Parent8{
    static void fun(){
        System.out.println("In child fun");
    }
}
public class Rule8 {
    public static void main(String[] args) {
        Parent8 obj = new Child8();
        obj.fun(); // it will give parent obj
    }



}
