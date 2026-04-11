package MultiTasking;

class MyThread5 extends Thread{
    static Thread mainThread; //reference to the main thread

    public void run(){
         try{
                 System.out.println("Child Thread: "+Thread.currentThread().getName());
                 //child thread waiting for main thread

             mainThread.join();
             System.out.println("This will never print");

         }catch (InterruptedException ie) {
             ie.printStackTrace();
         }
    }
}
public class JoinDeadLock {
    public static void main(String[] args) throws InterruptedException {

        MyThread5.mainThread = Thread.currentThread(); //stores the main thread

        MyThread5 t = new MyThread5();

        t.start();

        //Main thread waiting for child thread
        t.join();
        for (int i=0 ; i<10 ; i++){
            System.out.println("Main thread: "+ Thread.currentThread().getName());
        }
    }

}
