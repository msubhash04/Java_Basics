package threads;

public class Program08 {
    public static void main(String[] args) {
        //Yield() :- Whenever the thread wants to give another thread a chance to executes by pausing itself we use yield().
        // The threads which are in the queue shold have less priority then the paused thread otherwise this paused thread will complets its execution.
        MyThread08 myThread08 = new MyThread08();
        Thread t = new Thread(myThread08);
        t.start();
        t.yield();
        System.out.println("Priority of the main thread    "+Thread.currentThread().getPriority());
        for (int i=0;i<5;i++){
            System.out.println("Main thread...");
        }
        System.out.println("Main function execution completed.");
    }
}

class MyThread08 implements Runnable{

    @Override
    public void run() {
        Thread.currentThread().setPriority(3);
        System.out.println("Priority of the child thread    "+Thread.currentThread().getPriority());
        for(int i=0;i<5;i++){
            System.out.println("Child thread...");
        }
    }
}
