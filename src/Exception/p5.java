//Runtime Exception
//Arithmetic Exception
package Exception;

import java.util.ArrayList;

public class p5 {

    static void run(){
        System.out.println("Start run");
        try {
            System.out.println(10/0);
        }catch (ArithmeticException ae){
            System.out.println("Arithmetic exception ");
        }
        System.out.println("end run");
    }

    static void fun(){
        System.out.println("Start fun");
        run();
        System.out.println("End fun");
    }

    public static void main(String[] args) {
        System.out.println("Start main");
        fun();
        System.out.println("End main");
    }

}
