//Interface with Anonymous class
package InnerClass.Anonymous_Inner_Class;

interface Demo{

    abstract void fun();

}

public class p2 {

    public static void main(String[] args){

        Demo obj = new Demo() {
            @Override
            public void fun() {
                System.out.println("In fun");
            }
        };
        obj.fun();
    }
}
