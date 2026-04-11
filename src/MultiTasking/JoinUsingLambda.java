package MultiTasking;

public class JoinUsingLambda {
    public static void main(String[] args) throws InterruptedException {

        Thread t = new Thread(() ->{
            for (int i=0 ;i<10 ;i ++){
                System.out.println(Thread.currentThread().getName());
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        } );

        t.start();
        t.join();
        for (int i=0 ; i<10 ;i++){
            System.out.println(Thread.currentThread().getName());
        }
    }
}
