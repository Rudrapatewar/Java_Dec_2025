package MultiTasking;
class MyThread4 extends  Thread{

    public void run(){
        try {
            for (int i=0 ; i<5 ; i++){
                System.out.println(Thread.currentThread().getName());
                Thread.sleep(1000);
            }
        }catch (InterruptedException ie){
            ie.printStackTrace();
        }
    }
}
public class Join {
    public static void main(String[] args) throws InterruptedException {

        MyThread4 t = new MyThread4();
        t.start();
        t.join();

        for (int i=0 ; i<5 ;i++){
            System.out.println(Thread.currentThread().getName());
            Thread.sleep(1000);
        }

    }
}
