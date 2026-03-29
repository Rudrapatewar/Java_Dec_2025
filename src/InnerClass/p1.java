package InnerClass;

class Outer{

    class Inner{

        void dispInner(){
            System.out.println("In Inner-method");
        }
    }
    void dispOuter(){
        System.out.println("In Outer-Method");
    }
}
public class p1 {
    public static void main(String[] args){

        Outer outer = new Outer();
        Outer.Inner outin = outer.new Inner(); //obj creation of Inner class
        outin.dispInner();

        Outer obj2 = new Outer();
        Outer.Inner inObj2 = obj2.new Inner();
        inObj2.dispInner();

        Outer.Inner obj3 = outer.new Inner();
        obj3.dispInner();
    }



}
