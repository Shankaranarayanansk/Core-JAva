package Synchornization;

class Synchro3 {
    public static synchronized void Show1(String name) {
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

class User1 extends Thread {
    String name;

    User1(String name) {
        this.name = name;
    }

    public void run() {
        Synchro3.Show1(name); // calling static method directly
    }
}

public class Synchro2 {
    public static void main(String[] args) {
        // Creating two different objects here won't matter
        // because static synchronized locks on Synchro.class
        User1 ob1 = new User1("Shankar");
        // User1 ob2 = new User1("Leo");

        ob1.start();
        // ob2.start();
    }
}
