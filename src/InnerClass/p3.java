//Static Inner class
package InnerClass;

class P3Outer{

    static int x = 10;
    static class P3Inner{

        void disp(){
            System.out.println("In disp");
            System.out.println(x);
        }
    }
}

public class p3 {

    public static void main(String [] args){

        P3Outer.P3Inner obj = new P3Outer.P3Inner();
        obj.disp();
    }
}
