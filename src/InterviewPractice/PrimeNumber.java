package InterviewPractice;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the num");
        int num = sc.nextInt();
        boolean isPrime = true;
        for (int i=2 ; i<num/2 ;i++){

            if (num % i == 0) {
                isPrime = false;
            }
        }

        if (isPrime == true){
            System.out.println(num +" is prime number ");
        }else {
            System.out.println(num+ " is not a prime number ");
        }
    }
}
