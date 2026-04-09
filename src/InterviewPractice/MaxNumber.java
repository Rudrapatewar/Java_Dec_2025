//max number pahije tr Interger.MIN_VALUE ghaych

package InterviewPractice;

public class MaxNumber {

    static int maxNumber(int arr[]){

//        int max = Integer.MIN_VALUE;
            int max =0;
        for (int i=0 ; i< arr.length ; i++){
            if (max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args) {

        int arr[] = new int[]{2,5,1,4,6,89,5,4};
        System.out.println("Max number "+ maxNumber(arr));
    }
}
