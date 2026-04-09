//
/*      *             *
        * *         * *
        * * *     * * *
        * * * * * * * *
        * * * * * * * *
        * * *     * * *
        * *         * *
        *             *       */
package Pattern;

public class ButterflyPattern {
    public static void main(String[] args) {

        int n=4;

        for (int i=1 ; i<=n ; i++){

            //for 1st stars
            for (int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }

            // for spaces
            for (int j=1 ; j<=(2*(n-i)); j++){
                System.out.print("  ");
            }

            // for 2nd part stars
            for (int j=1 ; j<= i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for (int i=n ; i>=1; i--){

            //for 1st stars
            for (int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }

            // for spaces
            for (int j=1 ; j<=(2*(n-i)); j++){
                System.out.print("  ");
            }

            // for 2nd part stars
            for (int j=1 ; j<= i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}
