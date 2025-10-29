package Collections.Cursors;    

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDem {
    public static void main(String[] args) {

        // Create heterogeneous collection
        ArrayList<Object> list = new ArrayList<>();

        list.add("Java");     // String
        list.add(50);         // Integer
        list.add(12.75);      // Double
        list.add(true);       // Boolean
        list.add('A');        // Character

        // Get iterator
        Iterator<Object> itr = list.iterator();//

        // Iterate and check types
        while (itr.hasNext()) {
            Object obj = itr.next();

            if (obj instanceof String) {
                System.out.println("String value: " + obj);
            } else if (obj instanceof Integer) {
                System.out.println("Integer doubled: " + ((Integer) obj * 2));
            } else if (obj instanceof Double) {
                System.out.println("Double squared: " + ((Double) obj * (Double) obj));
            } else if (obj instanceof Boolean) {
                System.out.println("Boolean flipped: " + !((Boolean) obj));
            } else if (obj instanceof Character) {
                System.out.println("Character ASCII: " + (int)((Character) obj));
            } else {
                System.out.println("Unknown type: " + obj);
            }
        }
    }
}
