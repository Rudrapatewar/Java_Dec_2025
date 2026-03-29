//Multiple Catch 
package Exception;

import java.awt.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class p11 {

    static void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter player name");
        String pName = sc.next();
        System.out.println("Enter Player Jersy no");
        int jerNo = sc.nextInt();

        System.out.println("Enter index");
        int index = -1;

        try {
            index = sc.nextInt();
        }catch (InputMismatchException obj){

            System.out.println("Please enter valid index");
            sc.next();
            index = sc.nextInt();
        }

        try {
            System.out.println(pName.charAt(index));
        }catch (ArrayIndexOutOfBoundsException obj){
            System.out.println("Handling code 1");
        }catch (StringIndexOutOfBoundsException obj){
            System.out.println("Handling code 2");
        }
    }

    public static void main(String[] args) {
        System.out.println("Start main");
        input();
        System.out.println("End main");
    }
}
