package InterviewPractice;

import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number :");
        int num = sc.nextInt();
        int rev =0;

        while (num != 0){
            int digit = num%10;
            rev = rev*10 + digit;
            num /= 10;
        }

        if (num == rev){
            System.out.println("It is palindrome number");
        }else {
            System.out.println("It is not a palindrome number");
        }
    }
}
