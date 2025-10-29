
package Collections.Map;

import java.util.WeakHashMap;

public class WeakMapDem {
    public static void main(String[] args) {
        WeakHashMap<String,String>arr = new WeakHashMap<>();
        String s1 = new String("arun");
        String s2 = new String("kumar");
        arr.put(s1, "Developer");
        arr.put(s2, "Devops");
        System.out.println(arr);
        s1= null;
        System.gc();//even if not used internally it dones 
        System.out.println(arr);
    }
}
