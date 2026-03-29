package TCS_Practice;

import  java.util.*;

public class p5 {

    public static void main(String [] args){

        int arr[] = {1,0,2,0,1,0,2,1};

        int max =arr[0];
        for (int i=1 ; i<arr.length ; i++){

            if (max < arr[i]){
                    max = arr[i];
                    
            }
        }

        for (int i = 0 ; i< arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }
}
