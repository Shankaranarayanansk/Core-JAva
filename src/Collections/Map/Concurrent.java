package Collections.Map; 
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class Concurrent {
   public static void main(String[] args) {
    Hashtable<Integer,String> ma = new Hashtable<>();
    ma.put(10,"Shankar");
    ma.put(20,"is");
    ma.put(30,"a");
    ma.put(40,"Developer");
    ma.put(40,"Developer"); 
    ConcurrentHashMap<Integer,String> map = new ConcurrentHashMap<>();
    map.putAll(ma);
    for(Map.Entry<Integer,String>a:map.entrySet())
    {
        System.out.println(a);
        System.out.println(map.put(50,"Marketer")); 
    }
   }
}
