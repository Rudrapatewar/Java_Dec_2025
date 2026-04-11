package MultiTasking;

class Mythread6 implements Runnable{
    static Thread mainThread;  //reference to the main thread

    @Override
    public void run() {

        System.out.println("Child Thread: "+ Thread.currentThread().getName());

        //wait for main thread
        try {
            mainThread.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("This will never print");
    }
}

public class DeadLock {
    public static void main(String[] args)throws InterruptedException {

        Mythread6.mainThread= Thread.currentThread();

        Thread t = new Thread(new Mythread6());

        t.start();

        //waits for child thread
        t.join();
        System.out.println("Main Thread: "+Thread.currentThread().getName());
    }
}
