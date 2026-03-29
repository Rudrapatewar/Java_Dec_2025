//Rule 3 : if there is primitive then return type must be same but for class Co varant return type is allowed
package Polymorphism.Overriding;

class Parent3{

    int fun(int x){
        System.out.println("parent fun");
        return 0;
    }
}

class Child3 extends Parent3{

    /*void fun(int y){   //return type must be same
        System.out.println("child fun");
    }*/
}
public class Rule3A {

    public static void main(String[] args) {
        Parent3 obj = new Child3();
        obj.fun(10);
    }
}
