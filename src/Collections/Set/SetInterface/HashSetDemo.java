package Collections.Set.SetInterface;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {
    public static void main(String[] args) {

        // 1. Creating HashSet
        HashSet<String> set = new HashSet<>();

        // 2. Adding elements
        set.add("Apple");
        set.add("Banana");
        set.add("Mango");
        set.add("Orange");
        set.add("Grapes");

        // 3. Duplicate values not allowed
        set.add("Apple"); // ignored

        // 4. Null is allowed (only one)
        set.add(null);
        set.add(null); // ignored

        // 5. Print HashSet (no insertion order maintained)
        System.out.println("HashSet Elements: " + set);

        // 6. Size of HashSet
        System.out.println("Size: " + set.size());

        // 7. Check existence
        System.out.println("Contains Mango? " + set.contains("Mango"));
        System.out.println("Contains Pineapple? " + set.contains("Pineapple"));

        // 8. Remove element
        set.remove("Banana");
        System.out.println("After removing Banana: " + set);

        // 9. Iteration using Iterator
        System.out.println("Iterating with Iterator:");
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        // 10. Iteration using For-each loop
        System.out.println("Iterating with For-each:");
        for (String fruit : set) {
            System.out.println(fruit);
        }

        // 11. isEmpty()
        System.out.println("Is set empty? " + set.isEmpty());

        // 12. clear()
        set.clear();
        System.out.println("After clear(): " + set);
        System.out.println("Is set empty now? " + set.isEmpty());
    }
}