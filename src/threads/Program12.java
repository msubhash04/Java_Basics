package threads;

public class Program12 {
    public static void main(String[] args) {
        MyThread12 myThread12 = new MyThread12();
        Thread t = new Thread(myThread12);
        t.start();
        //If a thread want to interrupt the other thread then it can be done by using the interrupt().
        t.interrupt();
        System.out.println("Main thread completes its execution...");
    }
}

class MyThread12 implements Runnable{

    @Override
    public void run() {
//        for(int i=0;i<5;i++){
//            System.out.println("Child thread...");
//            try {
//                Thread.sleep(3000);
//            } catch (InterruptedException e) {
//                System.out.println("Thread interrupted...");
//                throw new RuntimeException(e);
//            }
//        }

        for(int i=0; i<5;i++){
            System.out.println("I am lazy thread...");
        }

        System.out.println("Child thread going into the sleeping state...");

        try{
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println("Thread got interrupted...");
            throw new RuntimeException(e);
        }

    }
}
