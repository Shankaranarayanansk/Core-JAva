package Multithreading;

class Shopkeeper {
    int stocks = 1000;

    synchronized void order(int count) {
       if (stocks < count) { // wait until enough stock
            try {
                System.out.println("Unavailable, wait for update");
                wait();
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        System.out.println("Order Placed Successfully");
        stocks -= count;
    }

    synchronized void load(int load) {
        stocks += load;
        System.out.println("Stocks were loaded");
        notifyAll(); // notify all waiting threads
    }
}

class Counter extends Thread {
    Shopkeeper ob;

    Counter(Shopkeeper ob) {
        this.ob = ob;
    }

    public void run() {
        ob.order(1100); // trying to order more than available
    }
}

public class InterThread extends Thread {
    Shopkeeper ob;

    InterThread(Shopkeeper ob) {
        this.ob = ob;
    }

    public void run() {
        try {
            System.out.println("Wait Arranging for your orders");
            Thread.sleep(2000); // simulate delay before loading stock
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        ob.load(200);
    }

    public static void main(String[] args) {
        Shopkeeper obj = new Shopkeeper();
        Counter obj2 = new Counter(obj);
        InterThread obj3 = new InterThread(obj);
        obj2.start();
        obj3.start();
    }
}
