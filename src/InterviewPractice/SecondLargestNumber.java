package InterviewPractice;

public class SecondLargestNumber {
    public static void main(String[] args) {

        int max = Integer.MIN_VALUE;
        int secMax =0;
        int arr[] = new int[]{10,25,25,6,8,2,58,98,52,2};

        for (int i=0 ; i< arr.length ; i++){

            if (max < arr[i]){
                secMax = max;
                max = arr[i];
            }
        }

        System.out.println("Largest number :" + max);
        System.out.println("Second Largest number : "+ secMax);
    }
}
