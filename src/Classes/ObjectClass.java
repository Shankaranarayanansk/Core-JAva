package Classes;

public class ObjectClass implements Cloneable {
    int c = 10;

    

    public static void main(String[] args)  throws CloneNotSupportedException {
        ObjectClass obj = new ObjectClass();
        ObjectClass obj2 = (ObjectClass)obj.clone();
        obj2.c = 80 ;
        System.out.println(obj2.c);
        System.out.println(obj.getClass());  //the changes not affected 
        System.out.println(obj.c);
        Integer a = 10;
        System.out.println(a.getClass());

        System.out.println(obj.hashCode());
        System.out.println(a.hashCode());

    }
}
