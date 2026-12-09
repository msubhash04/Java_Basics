package threads;

public class Program10 {
    public static void main(String[] args) {
        Thread mt = Thread.currentThread();
        MyThread10 myThread10 = new MyThread10();
        Thread t = new Thread(myThread10);
        t.start();
        //t.join()   //This enables then it will become the deadlock condition
        // Thread deadlock :-  Two threads are waiting to complete each others execution.
        for (int i=0; i<5; i++){
            System.out.println("Main thread...");
        }
    }
}

class MyThread10 implements Runnable{

    static Thread mt = null;

    @Override
    public void run() {
        try{
            mt.join();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        for(int i=0;i<5;i++){
            System.out.println("Child thread...");
        }
    }
}
