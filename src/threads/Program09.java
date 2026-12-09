package threads;

public class Program09 {
    public static void main(String[] args) throws InterruptedException{
        MyThread09 myThread09 = new MyThread09();
        Thread t = new Thread(myThread09);
        t.start();
        //join() :-  If a thread wants to wait until the other thread completes its execution then we go for the join().
       t.join();
        for(int i=0;i<5;i++){
            System.out.println("Main thread...");
//            Thread.sleep(5000);
        }
    }
}

class MyThread09 implements Runnable{

    @Override
    public void run() {
        for(int i=0; i<5; i++){
            System.out.println("first Child thread...");
        }
    }
}



