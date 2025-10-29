package Multithreading;

class Multi2 implements Runnable//way 1
{
    public void run()
    {
        System.out.println("Runnable interface overridded");
    }
}
public class Multi1 extends Thread {//way 2 
     public void run ()
     {
        System.out.println("over ridden class");
     }
        public static void main(String[] args) {
          Multi1 ob1 = new Multi1();
          ob1.start();
          System.out.println("Main method");//run 2 more time you can see that order changes 
          Multi2 ob2 = new Multi2();
          Thread t = new Thread(ob2);//if we not pass it call that empty run only so we pass
          t.start();    

        }    
}

