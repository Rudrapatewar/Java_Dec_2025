////multiple try-catch - parent exception should not be above to the child exception
//package Exception;
//
//import java.util.InputMismatchException;
//import java.util.Scanner;
//
//public class p9 {
//
//    void fun(){
//
//    }
//
//    public static void main(String[] args) {
//        p9 obj = new p9();
//        obj.fun();
//        obj= null;
//
//        try {
//            obj.fun();
//        }catch (RuntimeException re){
//            System.out.println("Runtime Exception catched");
//        }catch (ArithmeticException ae){
//            System.out.println("Arithmetic Exception catched");
//        }catch (NullPointerException ne){
//            System.out.println("Nullpointer exception");
//        }catch (Exception e){
//            System.out.println("Exception");
//        }
//    }
//}
