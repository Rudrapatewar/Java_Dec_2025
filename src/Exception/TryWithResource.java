package Exception;

import java.util.Scanner;

public class TryWithResource {

    public static void main(String[] args) {

        try(Scanner sc = new Scanner(System.in)) {

            int x = sc.nextInt();
            int y = sc.nextInt();

            int z= x/y;

            System.out.println(z);
        }catch (ArithmeticException ae){
            ae.printStackTrace();
        }
    }
}
