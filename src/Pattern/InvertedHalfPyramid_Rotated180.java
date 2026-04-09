/*         *
          **
         ***
        ****     */

package Pattern;

public class InvertedHalfPyramid_Rotated180 {
    public static void main(String[] args) {
        int n=4;

        for (int i=1 ; i<=n ; i++){
            // inner loop for  space
            for (int j = 1 ; j<=n-i ; j++){
                System.out.print(" ");
            }

            //inner loop for *
            for (int j=1 ; j<=i ; j++){
                System.out.print("*");
            }
            System.out.println();

        }
    }
}
