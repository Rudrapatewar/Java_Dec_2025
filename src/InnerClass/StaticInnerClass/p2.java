package InnerClass.StaticInnerClass;

class P2Outer{
    int x=10;
    static int y=20;
    static class P2Inner {
        void disp(){
            System.out.println("P2Inner disp");
//            System.out.println(x); // non static can not be refered from static
            System.out.println(y);
        }
    }
}
public class p2 {
    public static void main(String[] args) {
        P2Outer outObj = new P2Outer();
        P2Outer.P2Inner obj = new P2Outer.P2Inner();
        obj.disp();

    }

}
