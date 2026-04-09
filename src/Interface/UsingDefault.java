package Interface;
interface  Demo1{
    default void fun(){
        System.out.println("In fun");
    }
    void run();
}
class DemoChild1 implements  Demo1{

    public void run(){
        System.out.println("in run in DemoChild1");
    }
}
class DemoChild2 implements Demo1{

    public void run(){
        System.out.println("in run in Demochild2");
    }
}
class DemoChild3 implements Demo1{

    public void fun(){
        System.out.println("in DemoChild3 : Overriden fun");
    }
    public void run(){
        System.out.println("in DemoChild3 run");
    }
}
public class UsingDefault {

    public static void main(String[] args) {
        Demo1 obj1 = new DemoChild1();
        Demo1 obj2 = new DemoChild2();
        Demo1 obj3 = new DemoChild3();

        obj1.fun();
        obj1.run();

        obj2.fun();
        obj2.run();

        obj3.fun();
        obj3.run();
    }
}