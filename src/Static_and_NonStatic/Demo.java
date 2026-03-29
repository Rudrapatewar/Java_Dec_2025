package Static_and_NonStatic;

public class Demo {

    int x=10;
    static int y=20;

    public static void main(String[] args){
        Demo obj = new Demo();
        System.out.println(obj.x);
        System.out.println(y);

    }
}
