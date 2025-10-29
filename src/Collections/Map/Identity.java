package Collections.Map;

import java.util.IdentityHashMap;

public class Identity {
   public static void main(String[] args) {
     IdentityHashMap<String,String> arr = new IdentityHashMap<>();
     arr.put("Developer", "Shankar");
     arr.put("Developer ", "ShankarDev");
     System.out.println(arr);
   }
}
