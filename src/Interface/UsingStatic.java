package Interface;

interface SDemo{
    static void fun(){
        System.out.println("In fun");
    }

    void run();
}

class SDemoChild1 implements SDemo{
    public void run(){
        System.out.println("In run Demo child 1");
    }
}
class SDemoChild2 implements SDemo{
    @Override
    public void run(){
        System.out.println("In run DemoChild 2");
    }
}
public class UsingStatic {

    public static void main(String[] args) {

        SDemo obj = new SDemoChild1();
//        obj.fun();  Static methods in interface belong to the interface itself, not to objects
        obj.run();

        SDemo.fun();
    }
}
