package threads;

public class Program06 {
    //The thread using the interface Runnable...
    public static void main(String[] args) {
        MyThread06 myThread06 = new MyThread06();
        Thread t = new Thread(myThread06);
        t.start();
        for (int i=0;i<5;i++){
            System.out.println("Main thread...");
        }
        System.out.println("Completion of the main method");
    }
}

class MyThread06 implements Runnable{

    @Override
    public void run() {
        for(int i=0; i<5; i++){
            System.out.println("Child thread...");
        }
    }
}
