package InterviewPractice;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        int rev =0;
                                  // 1            2
        while (num != 0){        //165            16
            int digit = num%10;  //5               6
            rev = rev * 10 + digit; //0+5 = 5      50+6 = 56
            num= num/10 ;           //16           1
        }

        System.out.println("Reversed number "+ rev);
    }
}
