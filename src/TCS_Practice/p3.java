//Q3. At a fun fair, a street vendor is selling different colours of balloons. He sells N number of different colour of
//        balloons (B[]), The task is to find the colour (odd) of the balloon which is present odd number of times in the
//        bunch of balloons.
//        4
//        Note: If there is more than one colour which is odd in number, then the first colour in the array which is present
//        odd number of times is displayed. The colours of the balloons can all be either upper case or lower case in the
//        array. If all the inputs are even in number, display the message (All are even".
//        Example 1:
//
//        7-
//
//        [r.g.b,b.g.y.y]->)B[]
//        Elements B[O] to B[N-1], where each input element is separated by new line.
//        -> "r" colour balloon is present odd number of times in the bunch.
//        Output : r -> [r.g,b,b,g,y,v]
//        Explanation:
//        From the input array above: r: 1 balloon g: 2 balloons b: 2 balloons y : 2 balloons Hence, r is only the balloon
//        which is odd in number.

package TCS_Practice;
import java.util.*;

public class p3 {
    public static void main(String[] args) {

        // Input
        int N = 7;
        String[] B = {"r", "g", "b", "b", "g", "y", "y"};

        // HashMap to store frequency of each color
        HashMap<String, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < N; i++) {
            String color = B[i];
            map.put(color, map.getOrDefault(color, 0) + 1);
        }

        // Find first color with odd frequency
        boolean found = false;
        for (int i = 0; i < N; i++) {
            if (map.get(B[i]) % 2 != 0) {
                System.out.println(B[i]);
                found = true;
                break;
            }
        }

        // If all are even
        if (!found) {
            System.out.println("All are even");
        }
    }
}