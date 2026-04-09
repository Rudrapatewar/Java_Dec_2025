package Interface;
interface InterDemo{
    void fun(); // intenally public static void fun
    void run(); // internally publis static void run
}

class Demo implements  InterDemo{
    public void fun(){ // Jr public lihil nahi tr Error yeto => Attempting assign weaker access privilege
        System.out.println("In fun");
    }

    public void run(){
        System.out.println("In run");
    }
}
public class p1 {
    public static void main(String[] args) {
        InterDemo obj = new Demo();
        obj.fun();
        obj.run();
    }
}
