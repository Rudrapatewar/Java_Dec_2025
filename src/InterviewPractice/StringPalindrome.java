package InterviewPractice;

import java.util.Scanner;

public class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the string ;");
        String str = sc.next();
        String rev = "";

        for (int i= str.length()-1 ; i>=0 ; i--){

            rev += str.charAt(i);
        }

        if (rev.equals(str)){
            System.out.println("String is Palindrome ");
        }else {
            System.out.println("String is not Palindrome ");
        }
    }
}
