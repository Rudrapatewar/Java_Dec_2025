package MultiTasking;

public class GetName_SetName {
    public static void main(String[] args) {
        Thread t1 = Thread.currentThread();

        System.out.println("Before: "+ t1.getName());
        t1.setName("Rudra");
        System.out.println("After: "+t1.getName());
    }
}
