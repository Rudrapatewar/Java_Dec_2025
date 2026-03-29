//access same variable name from static P2Inner class
package InnerClass.StaticInnerClass;

class P1Outer {
    int x = 10;

    class P1Inner {
        int x = 20;

        void disp(P1Outer outObj) {
            int x = 30;
            System.out.println("P2Inner disp");
            System.out.println(x); //30
            System.out.println(this.x); //20
            System.out.println(outObj.x); // 10
        }
    }
}
public class p1 {

    public static void main(String[] args){

        P1Outer outObj = new P1Outer();
        P1Outer.P1Inner obj = outObj.new P1Inner();
        obj.disp(outObj);

    }
}
