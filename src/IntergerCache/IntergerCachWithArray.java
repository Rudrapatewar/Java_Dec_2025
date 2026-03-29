package IntergerCache;

public class IntergerCachWithArray {
    public static void main(String[] args) {

        int arr[] = new int[]{10,10,10}; // heap new obj no connection of interger cache
        Integer arr1[] = new Integer[] {10,10,10}; // elememts goes into the Integer cache in the heap
        System.out.println("Array : arr1");
        for (int i=0 ;i< arr.length ; i++){
            System.out.print(arr[i]+ " ");

        }
        System.out.println(" ");
        System.out.println("Array : arr2");
        for (int i=0 ; i< arr1.length ; i++){
            System.out.print(arr1[i]+ " ");
        }
        System.out.println("");
        System.out.println(arr); //new obj in array
        System.out.println(arr1); // L =>  loaction of (Interger) wrapper class
    }
}
