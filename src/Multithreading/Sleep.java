package Multithreading;

public class Sleep implements Runnable {
    public void run(){
        for (int i =1;i<=10;i++)
        {System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
               System.out.println(e);
            }
        }
        System.out.println("Times Up😢");
    }
    public static void main(String[] args) {
        Sleep sc = new Sleep();
        Thread ob = new Thread(sc);
        System.out.println(ob.getState());//return new 
        ob.start();
        System.out.println(ob.getState());//returns runnable
        System.out.println(ob.getState());//returns terminate
        System.out.println(ob.isAlive());//returns terminate
    }
}
