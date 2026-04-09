package Exception;

public class NestedTryCatch {

    void fun(){

    }
    public static void main(String[] args) {

        try {

            try {
                NestedTryCatch obj = new NestedTryCatch();
                obj = null;
                obj.fun();
            }catch (ArithmeticException e){
                System.out.println("exception");
            }
            System.out.println(10/0);
        }catch (Exception ae){
            System.out.println("Exception caught");
        }
    }
}
