package InterviewPractice;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt() , fact = 1;

        System.out.println("Factorials  are");
        for (int i = 1 ;i<=num ; i++){
            fact *= i;
        }

        System.out.println(fact);
    }
}
