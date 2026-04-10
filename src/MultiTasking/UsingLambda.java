package MultiTasking;

public class UsingLambda {
    public static void main(String[] args) {
        Thread t = new Thread(() -> {
            for (int i=0 ; i<=5 ; i++){
                System.out.println("Thread is running using lambda");
            }
        });
        t.start();
    }
}
