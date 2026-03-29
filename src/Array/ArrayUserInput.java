package Array;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ArrayUserInput {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements in array");
        for (int i=0 ; i<arr.length ; i++){
            arr[i] = sc.nextInt();
        }

        // print the elements in array
        System.out.println("Elements in array");
        for (int i=0 ; i< arr.length ; i++){
            System.out.print(arr[i]+ " ");
        }
    }
}
