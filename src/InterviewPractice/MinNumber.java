package InterviewPractice;

public class MinNumber {

    static int minNumber(int arr[]){

        int min = Integer.MAX_VALUE;

        for (int i=0 ; i< arr.length ; i++){
            if (min > arr[i]){
                min = arr[i];
            }
        }

        return min;
    }

    public static void main(String[] args) {

        int arr[] = new int[]{2,3,5,8,1,6,9};
        System.out.println("Min number "+ minNumber(arr));
    }
}
