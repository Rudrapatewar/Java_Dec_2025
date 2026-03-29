//Q1. Problem Statement -
//
//Given a string S (input consisting) of '*' and '#'. The length of the string is variable. The task is to find the
//minimum number of '*' or '#' to make it a valid string. The string is considered valid if the number of '*' and
//'#' are equal. The '*' and '#' can be at any position in the string.
//
//Note: The output will be a positive or negative integer based on number of '*' and '#' in the input string.
//
//        (*>#): positive integer
//        (#>*): negative integer
//        (# =* ): 0
//
//Example 1:
//
//Input 1: ### *** -> Value of S
//
//Output : 0 > number of * and # are equal

package TCS_Practice;

import java.util.Scanner;

public class p1 {

    public  static  void main(String [] args){

        Scanner sc = new Scanner(System.in);

        String input = sc.nextLine();

        char arr[] = input.toCharArray();
        int star = 0 , hash =0;
        for (int i=0 ; i<arr.length ; i++){

            if (arr[i] == '*'){
                star++;
            } else if (arr[i] == '#') {
                hash++;
            }
        }

        if (star > hash){
            System.out.println("1");
        }else if (star < hash){
            System.out.println("-1");
        }else {
            System.out.println("0");
        }

        sc.close();
    }
}
