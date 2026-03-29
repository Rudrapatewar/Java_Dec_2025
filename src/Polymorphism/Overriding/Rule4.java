//Rule 4 : If we try to minimize the scope of method then it will give error
package Polymorphism.Overriding;

class Parent4{
    public void fun(){
        System.out.println("in parent");
    }
}
class Child4 extends Parent4{
    public void fun(){  // if we did'n wrote the public it will give error as : Attempting to assign weaker access privilege
        System.out.println("In child ");
    }
}
public class Rule4 {
    public static void main(String[] args) {
        Parent4 obj = new Child4();
        obj.fun();
    }
}
