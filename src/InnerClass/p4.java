//using final keyword in inner class
package InnerClass;

class P4Outer{
    class P4Inner{

        static final int x= 10;

        void disp(){
            System.out.println(x);
        }
    }
}
public class p4 {

    public static void main(String[] args){
//        new P4Outer.new P4Inner().disp();
        P4Outer outobj = new P4Outer();
        P4Outer.P4Inner obj1 = outobj.new P4Inner();
        obj1.disp();
    }
}
