package TCS_Practice;
import java.util.*;
public class p2 {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){

            arr[i]= sc.nextInt();
        }
        int count1=1;
        for(int i=1;i<n;i++){
            int count=0;
            for(int j=0;j<i;j++){

                if(arr[i]>arr[j]){
                    count++;
                }
            }
            if (count++ == i) {
                count1++;
            }
            }
        System.out.println(count1);
        }
    }

