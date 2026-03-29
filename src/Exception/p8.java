//Arithmetic Exception - with user inputs
package Exception;

import java.util.Scanner;

public class p8 {

    static void run(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values");
        int x=  sc.nextInt();
        int y = sc.nextInt();

        try{
            System.out.println(x/y);
        }catch (ArithmeticException ae){
            System.out.println("Enter valid values ");
        }
    }

    static void fun(){
        System.out.println("In fun");
        run();
        System.out.println("end fun");
    }

    public static void main(String[] args) {

        fun();
        System.out.println("End code");
    }
}
