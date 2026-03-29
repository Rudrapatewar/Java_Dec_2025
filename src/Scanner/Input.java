package Scanner;
import  java.util.*;
public class Input {

    public static  void  main(String [] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter flat no :");
        int no = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter a flat name");
        String name = sc.nextLine();
        System.out.println(no+ " "+name);
        sc.close();
    }


}
