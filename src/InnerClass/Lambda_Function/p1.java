package InnerClass.Lambda_Function;

interface  Demo{

    void fum();
}
public class p1 {

    public static void main(String[] args){

        Demo obj = () -> System.out.println("in fun through lambda fun");
        obj.fum();
    }
}

// with parameter
//package InnerClass.Lambda_Function;
//
//interface  Demo{
//
//    void fum(int a);
//}
//public class p1 {
//
//    public static void main(String[] args){
//
//        Demo obj = (a) -> System.out.println("in fun through lambda fun");
//        obj.fum(20);
//    }
//}
