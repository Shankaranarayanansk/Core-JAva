package Classes;
class V1
{
    void show()
    {
        System.out.println("I am from V1");
    }
}
abstract class V2
{
    abstract void show();
}
public class AnonymousClass {
    public static void main(String[] args) { 
        V1 ob1 = new V1()//anonymous class which internally extends V1 class
        {
            void show()
            {
                System.out.println("I am from Anonymous Class");
            }
        };//here 
        ob1.show();
        V2 obj2 = new V2() {
            void show()
            {
                System.out.println("Edited method of v2 abstract");
            }
        };
        obj2.show();
        Thread obj3 = new Thread()
        {
            public void run()
            {
                System.out.println("I'm Running");
            }
        };
        obj3.start();
        Runnable obj4 = new Runnable() {
            public void run()
            {
                System.out.println("Runnable interface");
            }
        };
        Thread obj5 = new Thread(obj4);
        obj5.start();


    }
}
