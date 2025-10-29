package Multithreading;

public class Yield extends Thread {
    public void run()
    {
        for(int i=0;i<=10;i++)
        {
            System.out.println(i + Thread.currentThread().getName());
            Thread.yield();
        }
    }
    public static void main(String[] args) throws InterruptedException{
        Yield sc = new Yield();
        sc.start();
        Yield sc1 = new Yield();
        sc1.start();
    }
}
