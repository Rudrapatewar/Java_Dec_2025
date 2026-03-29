//Rule 3 : Co-varient return type is allowed
package Polymorphism.Overriding;

class Parent3B {

    Object fun(){
        System.out.println("in parent fun");
        return new Object();
    }
}

class Child3B extends Parent3B{

    String fun(){  //co-varient return type is allowed
        System.out.println("in child");
        return "shashi";
    }
}

public class Rule3B {

    public static void main(String[] args) {
        Parent3B obj = new Child3B();
        obj.fun();
    }

}
