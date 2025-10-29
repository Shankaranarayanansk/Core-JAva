package Collections.Map;

import java.util.HashMap;
import java.security.Map;
import java.util.Map;
public class Hash {
  public static void main(String[] args) {
    HashMap<Integer , String> map = new HashMap<>(); 
    map.put(1 ,  "Shankar");
    map.put(5 ,  null);
    map.put(1 ,  "leo");
    map.put(7 ,  "leo");
    map.put(8 ,  "leo");
    System.out.println(map);
    HashMap <Integer, String> arr = new HashMap<>();
    arr.putAll(map);
    arr.put(134, "Shankar");
    System.out.println(arr);

    //putifAbsent
    arr.putIfAbsent(5, "Dass");
    System.out.println(arr); 
    System.out.println(arr.containsKey(5));
    System.out.println(arr.containsValue("leo"));
    System.out.println(arr.get(5));
    arr.remove(1);
    System.out.println(arr.size());
    System.out.println(arr);

    System.out.println(arr.entrySet()+"hi");

    System.out.println(arr.values());//collection objects
    System.out.println(arr.keySet() );
    for(Map.Entry<Integer,String> e : arr.entrySet())
    {
      // System.out.println(e);
      System.out.println(e.getKey() +"->"+e.getValue());
    }

  }
}
