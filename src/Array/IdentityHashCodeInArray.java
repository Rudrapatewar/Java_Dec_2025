package Array;

public class IdentityHashCodeInArray {
    public static void main(String[] args) {

        int x = 10;
        Integer y=10;

        System.out.println(System.identityHashCode(x));
        System.out.println(System.identityHashCode(y));

        int z=10;
        System.out.println(System.identityHashCode(z));
    }
}
