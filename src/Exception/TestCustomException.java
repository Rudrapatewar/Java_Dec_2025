package Exception;

import java.util.Scanner;

public class TestCustomException {

    private static  int age;
    static void Validate() throws InvalidAgeException{

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your age");
        age = sc.nextInt();

        if (age <18){
            throw new InvalidAgeException("Invalid age , you are not eligible to vote");
        }else {
            System.out.println("Welcome to vote");
        }
    }

    public static void main(String[] args) {

        try {
            Validate();
        }catch (InvalidAgeException e){
            System.out.println("Exception caught : "+ e);
        }
    }
}
