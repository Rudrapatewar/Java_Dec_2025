//comma separated , and space separated

package String;

import java.util.*;

public class CommaSepareted {

    public static  void  main(String [] args){

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        if (input.startsWith("{") && input.endsWith("}")){
            input = input.substring(1,input.length()-1);
        }

        String str[] = input.split(",");

        ArrayList<Integer> arr = new ArrayList<>();
        for (String s: str){
            int num = Integer.parseInt(s);
            arr.add(num);
        }

        for (int i:arr){
            System.out.print(i + " ");
        }
        sc.close();
    }

}
