package threads;

public class Program14 {
    public static void main(String[] args) throws InterruptedException {
        MyThread14 myThread14 = new MyThread14();
        Thread t1 = new Thread(()->myThread14.syncA(),"T1");
        Thread t2 = new Thread(()->myThread14.syncB(),"T2");

        Thread t3 = new Thread(()->myThread14.nonsync(),"T3");

        t1.start();
        Thread.sleep(2000);
        t2.start();
        Thread.sleep(2000);
        t3.start();

    }
}

class MyThread14{

    public synchronized void syncA(){
        for(int i=1;i<=5;i++) {
            System.out.println(Thread.currentThread().getName() + " syncA function...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public synchronized void syncB(){
        for(int i=1;i<=5;i++){
            System.out.println(Thread.currentThread().getName()+" syncB function...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void nonsync(){
        for(int i=1; i<=5; i++){
            System.out.println(Thread.currentThread().getName()+"  nonSync function...");
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
