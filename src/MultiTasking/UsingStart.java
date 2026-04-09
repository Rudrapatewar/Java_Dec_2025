package MultiTasking;

class MyThread extends Thread{

    @Override
    public void run(){
        for (int i=0 ;i<10 ; i++){
            System.out.println("Child Thread");
        }
    }
}

public class UsingStart {
    public static void main(String[] args) {

        MyThread t = new MyThread();
        t.start(); //here 2 diff threads are created main and child
        for (int i=0 ;i<10 ;i++){
            System.out.println("Main thread");
        }
    }
}
