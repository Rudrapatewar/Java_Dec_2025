package MultiTasking;

class Task implements Runnable{
    volatile boolean flag = true;

    @Override
    public void run(){
        while (flag){

        }
        System.out.println("Stopped");
    }
    void stop(){
        flag = false;
    }

}
public class Volatile {
    public static void main(String[] args)throws InterruptedException {

       Task task = new Task();
       Thread t1 = new Thread(task);

       t1.start();

       //let the thread run for 2 seconds
        Thread.sleep(2000);

        System.out.println("Stopping thread...");
        task.stop();
    }

}
