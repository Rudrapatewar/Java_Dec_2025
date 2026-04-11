package MultiTasking;

public class DeadLockUsingLambda {
    static Thread mainThread;
    public static void main(String[] args) throws InterruptedException {

        Thread t = new Thread(() -> {
            System.out.println("Child Thread:"+Thread.currentThread().getName());
            //waits for main thread to complete its operation

            try {
                mainThread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("This will never print");
        });

        mainThread = Thread.currentThread();
        t.start();
        //waits for child thread

        t.join();

        System.out.println("Main Thread: "+ Thread.currentThread().getName());
    }
}
