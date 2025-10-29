package Collections.List;
import java.util.LinkedList;
public class LinkedListDem {
    public static void main(String[] args) {
        LinkedList<Integer> obj1 = new LinkedList<>();
        obj1.add(1);    
       obj1.addFirst(30);
        obj1.add(3);
        System.out.println(obj1);

        LinkedList ob2 = new  LinkedList();
        ob2.add(20);
        ob2.add("Shankar");
        ob2.addAll(obj1);
        System.out.println(ob2);
        System.out.println(ob2.indexOf(30));
        
        obj1.clear();
        System.out.println(ob2);

        System.out.println(obj1);
 
        System.out.println(ob2.contains(30));


        
    }
}

