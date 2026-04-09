package Pattern;

public class PalindromePattern {
    public static void main(String[] args) {
        int n=5;

        for (int i=1 ; i<=n ; i++){
            int num=1;
            //for space
            for (int j=1 ; j<=n-i ; j++){
                System.out.print(" ");
            }

            //for number 1st half
            for (int j=i ; j>=1 ; j--){
                System.out.print(j);
            }

            //for number : second half
            for (int j=2 ; j<=i ; j++ ){
                System.out.print(j);
            }
            System.out.println();
        }

    }

}
