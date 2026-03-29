package Static;

public class StaticBlock {
    static {
        System.out.println("In static"); // static excutes before main
    }

    public static void main(String[] args) {
        System.out.println("In main method");
    }
}
