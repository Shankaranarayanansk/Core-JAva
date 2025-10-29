package Collections.Map;

import java.util.Hashtable;

public class HashTable {
  public static void main(String[] args) {
    // legacy class slow but thread safe 
    Hashtable<Integer,String> ma = new Hashtable<>();
    ma.put(10,"Shankar");
    ma.put(20,"is");
    ma.put(30,"a");
    ma.put(40,"Developer");
    ma.put(40,"Developer");
    System.out.println(ma);
  }
}
