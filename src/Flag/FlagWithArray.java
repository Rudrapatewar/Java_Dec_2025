package Flag;

import java.util.Scanner;

public class FlagWithArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array size");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the elements in array");
        for (int i=0 ; i< arr.length ; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the number that we have to find");
        int num = sc.nextInt();
        boolean flag = false;
        for (int i=0 ; i< arr.length ; i++){
            if (num == arr[i]){
                flag = true;
                break;
            }
        }
        if (flag == true){
            System.out.println(num +" is present");
        }else {
            System.out.println(num + " is not present");
        }
    }
}
