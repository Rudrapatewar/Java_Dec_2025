package InnerClass;

class Outer1{

    int x = 10;
    static  int y= 20;

    class Inner1{
        void  disp(){
            System.out.println(x);
            System.out.println(y);
        }
    }
}

public class p2 {
    public static void main(String[] args){
        /*
        Outer1 outObj1 = new Outer1();
        Outer.Inner obj1 = outObj1.new Inner();
        obj.disp();
         */
        new Outer1().new Inner1().disp(); // Constructor Chaining
    }
}
