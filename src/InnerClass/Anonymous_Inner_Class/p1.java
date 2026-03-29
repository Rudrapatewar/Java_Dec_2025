package InnerClass.Anonymous_Inner_Class;

class Parent{
    void fun(){
        System.out.println("in Parent fun");
    }
}

public class p1 {

    public static void main (String[] args) {
        //overriding
        Parent obj = new Parent() {
            void fun() {
                System.out.println("Clent$s1-fun");
            }
        };
        obj.fun();

        Parent obj2 = new Parent(){

        };
        obj2.fun();
    }

}
