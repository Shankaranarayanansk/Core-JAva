package Multithreading;

class A {
    synchronized void m1(B ob1)// gets class B object
    {
        System.out.println("M1 started");
        ob1.m4();
    }

    synchronized void m2() {
        System.out.println("M2 Started");

    }
}

class B {
    synchronized void m3(A ob3) {
        System.out.println("M3 Started");
        ob3.m2();
    }

      synchronized void m4() { //all method synchro means then deadlock sure occur
        System.out.println("M4 Started");

    }
}

class C extends Thread {
    A ob1;
    B ob2;

    C(A ob1, B ob2) {
        this.ob1 = ob1;
        this.ob2 = ob2;
    }

    public void run() {
        ob2.m3(ob1);
    }
}

public class Deadlock1 extends Thread {
    A ob1;
    B ob2;

    Deadlock1(A ob1, B ob2) {
        this.ob1 = ob1;
        this.ob2 = ob2;
    }

    public void run() {
        ob1.m1(ob2);
    }

    public static void main(String[] args) {
        A obj1 = new A();
        B obj2 = new B();
        C obj3 = new C(obj1, obj2);
        Deadlock1 obj = new Deadlock1(obj1, obj2);
        obj3.start();
        obj.start();

    }
}
//remains in runnable state 