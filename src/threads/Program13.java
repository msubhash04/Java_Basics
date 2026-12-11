package threads;

public class Program13 {
    public static void main(String[] args) {
        Display d1 = new Display();
        MyThread13 t1=new MyThread13(d1,"Raghu");
        MyThread13 t2 = new MyThread13(d1,"Sululu");
        t1.start();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        t2.start();
    }
}

class MyThread13 extends Thread{
    Display d;
    String name;

    public MyThread13(Display d,String name){
        this.d=d;
        this.name=name;
    }

    public void run(){
        try {
//            d.syncA(name);
            d.asyncB(name);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}

class Display{
    public synchronized void syncA(String name) throws InterruptedException {
        for(int i=1; i<=5; i++){
            System.out.print("Good Morning : ");
            Thread.sleep(2000);
            System.out.println(name);
        }
    }

    public void asyncB(String name) throws InterruptedException {
        for(int i=1; i<=5; i++){
            System.out.print("Good Morning : ");
            Thread.sleep(2000);
            System.out.println(name);
        }
    }
}
