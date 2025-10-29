package Collections.Cursors;
//both forward and backward and reverse direction
 
import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorDem {
  public static void main(String[] args) {
    ArrayList  all = new ArrayList<>();
    all.add(900);
    // all.add("all");
    ArrayList  al = new  ArrayList<>();
    al.addAll(all);
    al.add(100);
    al.add(200);
    al.add(300);
    // al.add("Shankar");
    ListIterator <Integer> arr = al.listIterator();
    while(arr.hasNext())
    {
        arr.next();//it makes the cursor to end 
    }
    while(arr.hasPrevious())
    {
        Integer b = (Integer)arr.previous();
        // System.out.println(b);
        if(b==100)
           arr.set(700);
        else if(b==200)
           arr.remove();
        else if(b==300)
           arr.add(500);      //will added in removed space 
    }
    System.out.println(al);
  }
}
