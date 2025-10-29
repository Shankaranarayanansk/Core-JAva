package Classes;

public class Wrapper {
    public static void main(String[] args) {
        int a = 10;
        Integer a1 = Integer.valueOf(a);// boxing
        Integer a2 = a;// autoboxing
        System.out.println(a2);
        System.out.println(a1.getClass());
        // wrapper to primitive
        Boolean b = true;
        boolean b1 = b.booleanValue();// Unboxing
        boolean b2 = b;// autoUnboxing
        System.out.println(b1);
        System.out.println(b2);
    }
}
