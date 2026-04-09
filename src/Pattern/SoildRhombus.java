 /*              * * * * *
              * * * * *       in this we can say that spaces are decreasing as the i increasing
            * * * * *         so for space we can do that space == n-i
          * * * * *           and for star = j<=n because stars are same as n
        * * * * *               */
 package  Pattern;

public class SoildRhombus {
    public static void main(String[] args) {

        int n=5;

        for (int i=1 ; i<=n ; i++){
            //for space
            for (int j= 1 ; j<=n-i ; j++){
                System.out.print("  ");
            }
            // for stars
            for (int j=1 ; j<=n ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
