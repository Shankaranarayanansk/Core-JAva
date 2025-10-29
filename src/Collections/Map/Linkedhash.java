package Collections.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Linkedhash {
    public static void main(String[] args) {
        LinkedHashMap<Integer , String> map = new LinkedHashMap<>(); 
        map.put(1 ,  "Shankar");
        map.put(5 ,  null);
        map.put(1 ,  "leo");  // overrides "Shankar"
        map.put(7 ,  "leo");
        map.put(8 ,  "leo");
        System.out.println("LinkedHashMap: " + map);

        HashMap<Integer, String> arr = new HashMap<>();
        arr.putAll(map);
        arr.put(134, "Shankar");
        System.out.println("HashMap after putAll: " + arr);

        arr.putIfAbsent(5, "Dass");
        System.out.println("After putIfAbsent: " + arr); 

        System.out.println("Contains key 5? " + arr.containsKey(5));
        System.out.println("Contains value 'leo'? " + arr.containsValue("leo"));
        System.out.println("Value of key 5: " + arr.get(5));

        arr.remove(1);
        System.out.println("Size after remove: " + arr.size());
        System.out.println("HashMap now: " + arr);

        System.out.println("Entry set: " + arr.entrySet());
        System.out.println("Values: " + arr.values());
        System.out.println("Keys: " + arr.keySet());

        for (Map.Entry<Integer, String> e : arr.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
