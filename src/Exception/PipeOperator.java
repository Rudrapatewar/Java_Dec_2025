package Exception;

public class PipeOperator {

    public static void main(String[] args) {

        try{

            System.out.println(10/0);
            String s =null;
            s.concat("hello");
            System.out.println(s);

        }catch (ArithmeticException | NullPointerException e){ // ithe Exception chalat nahi karan parent aahe
            e.printStackTrace();
        }
    }
}
