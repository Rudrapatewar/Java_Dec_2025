//Rule 7 : if the method in parent is static then it will not override
package Polymorphism.Overriding;

class Parent7{
    static void fun(){
        System.out.println("in parent");
    }
}

class Child7 extends Parent7{
    /*void fun(){       this will give error
        System.out.println("in child");
    }*/
}

public class Rule7 {
    public static void main(String[] args) {
        Parent7 obj = new Child7();
        obj.fun();
    }
}
