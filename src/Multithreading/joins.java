package Multithreading;

public class joins extends Thread {
    public void run()
    {
        for (int i=0;i<=9;i++)
        {
            System.out.println(i + Thread.currentThread().getName());
        }
    }
    public static void main(String[] args) throws InterruptedException {
        joins sc = new joins();//thread 1
        sc.start();
        joins sc1 = new joins();//thread 2
        sc1.start();
        sc.join();
        
    } 
}
