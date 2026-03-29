//NullPointer Exception
package Exception;

class Demo{
    void fun(){
        System.out.println("In fun");
    }

    void run(){
        System.out.println("In run");
    }
}
public class p6 {

    public static void main(String[] args) {

        Demo obj = new Demo();
        obj.fun();
        obj = null;
        obj.run(); // Null pointer Exception
    }
}
