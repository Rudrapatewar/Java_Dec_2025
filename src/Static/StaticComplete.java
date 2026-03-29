package Static;

public class StaticComplete {

    static int x=10; //static variable

    static {  //static block
        System.out.println("In static block");
    }

    static void fun(){//static method
        //static int x =10; static method madhe static variable initialize karu shakat nahi
        x =20; // reassign karu shkato pan initize karu shakat nahi
        int y=20;
        System.out.println("In static method : fun");
    }

    public static void main(String[] args) {
        StaticComplete obj = new StaticComplete();
        System.out.println(obj.x);
        System.out.println(x);
        fun();
    }
}
