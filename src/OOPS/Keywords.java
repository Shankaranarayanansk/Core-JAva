package OOPS;

//final class Demo {
class Demo{
    int b = 400;
//    final void sample ()
     void sample()
    {
    	System.out.print("Welcome to sample");
    }
}

public class Keywords extends Demo {
//    final int a = 90;
	int a ;
    int b = 50;

    void method(int a) {
        this.a = a;  // 'this.a' refers to instance variable, 'a' refers to method parameter
    }
    void sample()
    {
    	System.out.println("Getout makkaley");
    }
    void methodA(int b) {
        System.out.println(super.b);  // Accesses 'b' from parent class Demo
    }

    public static void main(String[] args) {
        Keywords obj = new Keywords();
        obj.method(90);             // sets instance variable 'a' = 90
        System.out.println(obj.a);  // prints 90
        obj.methodA(30);
        obj.sample();
        System.out.println(obj.b);  // prints 50 (child class variable shadows parent one)
    }
}
