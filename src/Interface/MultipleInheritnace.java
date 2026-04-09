package Interface;

interface Parent1{
    default void fun(){
        System.out.println("In dafult fun-paret1");
    }
}
interface Parent2{

    static void fun(){
        System.out.println("In default fun parent2");
    }
}

class MDemo implements Parent1,Parent2{

}
public class MultipleInheritnace {

    public static void main(String[] args) {
        MDemo obj = new MDemo();
        obj.fun();
    }
}
