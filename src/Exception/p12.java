package Exception;

public class p12 {

    public static void main(String[] args) {

        try{
            System.out.println(10/0);
        }finally {
            System.out.println("Runs!");
        }
    }
}
