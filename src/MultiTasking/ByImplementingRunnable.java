package MultiTasking;

class MyRunnable implements Runnable{

    @Override
    public void run() {
        System.out.println("Thread using Runnable...");
    }
}

public class ByImplementingRunnable {
    public static void main(String[] args) {

        Thread t = new Thread(new MyRunnable());
        t.start();

    }

}
