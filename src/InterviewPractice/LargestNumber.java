package InterviewPractice;

public class LargestNumber {
    public static void main(String[] args) {

        int max = Integer.MIN_VALUE;

        int arr[] = new int[]{10,20,30,40,80,515,45,2,96};

        for (int i=0 ; i< arr.length ; i++){

            if (max < arr[i]){
                max = arr[i];
            }
        }
        System.out.println("Max number : "+ max);
    }
}
