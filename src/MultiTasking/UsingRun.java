package MultiTasking;

class MyThread1 extends Thread{

    @Override
    public void run(){
        for (int i=0 ;i<10 ; i++){
            System.out.println("Child Thread");
        }
    }
}

public class UsingRun {
    public static void main(String[] args) {

        MyThread1 t = new MyThread1();
        t.run(); //here only 1 thread is created and the flow is also fixed i.e. in this case 1st 10 lines Child thread and then Main Thread
        for (int i=0 ;i<10 ;i++){
            System.out.println("Main thread");
        }
    }
}
