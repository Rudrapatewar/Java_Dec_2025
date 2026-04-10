package MultiTasking;

class MyThread2 extends Thread{
    public void run(){
        System.out.println("Thread is running...");
    }
}
public class ByExtendingThreadClass{

    public static void main(String[] args) {
        MyThread2 t = new MyThread2();
        t.start();  //always use start it creates the new thread
    }
}
