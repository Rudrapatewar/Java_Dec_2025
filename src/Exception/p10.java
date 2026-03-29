//Try catch finally
package Exception;

import java.util.Scanner;

public class p10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int y = sc.nextInt();

        try{
            System.out.println(x/y); // jr ithe null takla tr nullPointerException n yeta InputMissMatchException yeyil
        }catch (NullPointerException ne ){
            System.out.println("NullPointer Exception");
        }catch (ArithmeticException ae){
            System.out.println("Arithmetic Exception");
        }finally {
            System.out.println("in finally block");
            System.out.println("clean up code");
        }
    }

}
