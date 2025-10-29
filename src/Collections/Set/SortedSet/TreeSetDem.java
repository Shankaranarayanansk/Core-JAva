package Collections.Set.SortedSet;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDem {
    public static void main(String[] args) {
        TreeSet<Integer> arr = new TreeSet<>();
        arr.add(400);
        arr.add(400);
        arr.add(490);
        arr.add(460);
        arr.add(440);
        for (Integer a : arr)
        {
            System.out.println(a);
        }
        System.out.println("By iterator");
        Iterator <Integer> al = arr.iterator();
        while(al.hasNext())
        {
            System.out.println(al.next());
        }
    }
}
