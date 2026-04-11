package MultiTasking;

public class Yield {
    public static void main(String[] args) {

        Thread t1 = new Thread(() ->{
            for (int i=0 ; i<5 ; i++){
                System.out.println("Thread 1:"+ i);
                Thread.yield();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i=0 ; i<5 ; i++){
                System.out.println("Thread 2:"+ i);
                Thread.yield();
            }
        });

        t1.start();
        t2.start();
    }
}
