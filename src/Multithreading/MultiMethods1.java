package Multithreading;

class Multi3 extends Thread {
    public void run() {
        System.out.println("overridden multi2");
    }
}

public class MultiMethods1 extends Thread {
    public void run() {
        for (int i = 0; i <= 2; i++) {
            System.out.println("thread 1");
        }
    }   

    public static void main(String[] args) {
        MultiMethods1 obj1 = new MultiMethods1();
        obj1.start();
        obj1.setPriority(10);
        Multi3 obj2 = new Multi3();
        obj2.start();
        // obj1.setName("!st thread");
        Thread.currentThread().setName("Main Thread");
        System.out.println(Thread.activeCount());
        System.out.println(Thread.currentThread().getName());
        System.out.println(obj1.getName());
        System.out.println(obj1.getState());
    }
}
