package Collections.List;
import  java.util.ArrayList;
public class ArrayListDem {
   public static void main(String[] args) {
    ArrayList <Integer> a = new ArrayList<>();
    a.add(10);
    a.add(20);
    a.add(20);
    a.add(30);
    a.add(2, null); 
    System.out.println(a);
    ArrayList ob = new ArrayList();
    ob.add("hello");
    ob.add('A');
    ob.add(120);
    ob.addAll(a);
   //  ob.addAll(0, a);  
   System.out.println(ob.get(0));
   System.out.println(ob);

   //to return as string then use typecaste
   String ab = (String)ob.get(0);
   System.out.println(ab);
   //replace 
   ob.set(0,"Hi");
   System.out.println(ob);
   //To remove 
   ob.remove(0);
   System.out.println(ob);
   // ob.removeAll(a);//need give collection name 
   System.out.println(ob);
   //retain 
   ob.retainAll(a);
   System.out.println(ob);

   //clear && isEmpty 
   a.clear();
   System.out.println(a);//object will avai elements delete
   System.out.println(a.isEmpty());
   } 
}
