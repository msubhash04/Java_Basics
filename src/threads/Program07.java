package threads;

public class Program07 {
    public static void main(String[] args) {
        MyThread07 myThread07 = new MyThread07();
        Thread t1 = new Thread();
        Thread t2 = new Thread(myThread07);

        t1.start();    //New thread will be created and executed.
        /*
        Main thread...
        Main thread...
        Main thread...
        Main thread...
        Main thread...
        Main function completed...
         */

//        t2.start();   //New thread will be created and executed.

        //The run() methods will be executed like normal function call...
//        t1.run();
//        t2.run();

        //Here the run() will be executed as normal function but the start() will throw and error like the symbol not found start().
//        myThread07.start();
//        myThread07.run();

        for (int i=0;i<5;i++){
            System.out.println("Main thread...");
        }
        System.out.println("Main function completed...");
    }
}

class MyThread07 implements Runnable{

    @Override
    public void run() {
        for(int i=0; i<5; i++){
            System.out.println("Child thread...");
        }
    }
}
