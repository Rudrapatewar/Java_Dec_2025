package MultiTasking;

class MyThread3 extends Thread{

    public void run(){

        while (true){
        System.out.println(getName());
            try {
                Thread.sleep(1000);
            }catch (InterruptedException ie){
                ie.printStackTrace();
                break;
            }
        }
    }
}
public class Sleep {
    public static void main(String[] args) throws InterruptedException {

        MyThread3 t = new MyThread3();
        t.start();

        Thread.sleep(1000);
        t.interrupt();
    }

}
