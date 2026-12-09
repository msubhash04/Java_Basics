package threads;

public class Program11 {
    public static void main(String[] args) {
        MyThread11 myThread11 = new MyThread11();
        Thread t = new Thread(myThread11);
        t.start();

        for(int i=0;i<5;i++){
            System.out.println("Main thread...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

class MyThread11 implements Runnable{

    @Override
    public void run() {
        for (int i=0;i<5;i++){
            System.out.println("Child thread...");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
