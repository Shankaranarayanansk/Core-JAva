package Multithreading;

public class DeamonThread extends Thread{
    public void run()
    {
        for(int i=0;i<=20;i++)
        {
            System.out.println("Deamon Thread no: "+i);
            try {
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    } 
    public static void main(String[] args)  {
        DeamonThread obj = new DeamonThread();
        obj.setDaemon(true);
        obj.start();
        System.out.println(obj.isDaemon());
        for(int i = 0;i<=10;i++)
        {
            System.out.println("Main thread no: "+i);
            try {
                
                Thread.sleep(500);
            } catch (Exception e) {
               System.out.println(e);
            }
        }
    }
}
