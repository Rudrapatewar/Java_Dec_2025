//Q4. There are total n number of Monkeys sitting on the branches of a huge Tree. As travelers offer Bananas and Peanuts, the
//
//        Monkeys jump down the Tree. If every Monkey can eat k Bananas and j Peanuts. If total m number of Bananas and p number
//        of Peanuts are offered by travelers, calculate how many Monkeys remain on the Tree after some of them jumped down to eat
//
//        At a time one Monkeys gets down and finishes eating and go to the other side of the road. The Monkey who climbed down
//
//        does not climb up again after eating until the other Monkeys finish eating.
//
//        Monkey can either eat k Bananas or j Peanuts If for last Monkey there are less than k Bananas left on the ground or less than
//        Peanuts left on the ground, only that Monkey can eat Bananas(<k) along with the Peanuts(<j).
//
//        Write code to take inputs as n, m, p, k, j and return the number of Monkeys left on the Tree.
//
//        Where, n= Total no of Monkeys
//
//        k= Number of eatable Bananas by Single Monkey (Monkey that jumped down last may get less than k Bananas)
//        j = Number of eatable Peanuts by single Monkey (Monkey that jumped down last may get less than j Peanuts)
//        m = Total number of Bananas
//
//        p = Total number of Peanuts
//
//        Remember that the Monkeys always eat Bananas and Peanuts, so there is no possibility of k and j having a value zero.
package TCS_Practice;


import java.util.*;

public class p4 {

    public static int reaminingM(int n , int k , int j , int m , int p){

        //System.out.println("eka monkey kiti banana khale");
        int singleMB = m/k;
        int singleMP = p/j;

        int total = singleMP+singleMB;

        if (m%k != 0 || p%j != 0){
            total++;
        }
        int rem = n - total;

        if (rem < 0) {
            rem = 0;
        }
        return  rem;
    }


    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total no of monkeys");
        int n = sc.nextInt();

        System.out.println("Enter the  no of Banana eaten by a monkeys");
        int k = sc.nextInt();

        System.out.println("Enter the  no of Peanuts eaten by a monkeys");
        int j = sc.nextInt();

        System.out.println("Enter the total no of Bananas");
        int m = sc.nextInt();

        System.out.println("Enter the total no of Peanuts ");
        int p = sc.nextInt();

        int ans = reaminingM(n , k , j , m,p);

        System.out.println("total number of remaining "+ ans);

    }
}
