package Array;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ArrayUsingBufferedReader {

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter the array size");
        int size = Integer.parseInt(br.readLine());
        int arr[] = new int[size];

        System.out.println("Enter the Elements in tha array");
        for (int i=0 ; i<arr.length ; i++){
            arr[i]=Integer.parseInt(br.readLine());
        }

        System.out.println("User array");
        for (int i=0 ; i<arr.length ; i++){
            System.out.println(arr[i]);
        }

    }
}
