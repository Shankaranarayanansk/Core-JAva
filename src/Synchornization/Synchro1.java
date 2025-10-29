package Synchornization; 
class Synchro {
    public synchronized  void Show1(String name) {
        System.out.println("Welcome to GNC World");
        try {
            Thread.sleep(1500);
            System.out.println("Offer for you " + name);
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e);
        }

    }
} 
class User1 extends Thread
{
    Synchro ob;
    String name;
    User1(Synchro ob, String name)
    {
        this.ob = ob;
        this.name = name;
    }
    public void run()
    { 
        ob.Show1(name);
    }
}
public class Synchro1 {

    public static void main(String[] args) { 
        Synchro obj1 = new Synchro(); 
        User1 ob1 = new User1(obj1, "Shankar");
        User1 ob2 = new User1(obj1, "leo");
        ob1.start();
        ob2.start();
    }

}
