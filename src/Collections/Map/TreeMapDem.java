package Collections.Map;

import java.util.TreeMap;
class demo implements Comparable<demo>
{
    Integer a;
    demo(Integer a)
    {
        this.a = a;
    }
    public int compareTo(demo obj)
    {
        //custom sorting 
        return a.compareTo(obj.a);//ascending
        // return obj.a.compareTo(a);
    }
    public String toString()
    {
       return a+" ";
    }
}
public class TreeMapDem
{
    public static void main(String[] args) {
        TreeMap<Integer,String> arr = new TreeMap<>();
        arr.put(3, "C++");
        arr.put(2, "java");
        String a = new String("GO");
        Integer a1 = new Integer(20);
        arr.put(a1, a);
        a1 = null;
        // a = null;//the val will not null possible in  WeakHashmap
        // System.gc();//
        System.out.println(arr);
        TreeMap<demo,String> obj = new TreeMap<>();
        //key Object must implement the comparable 
        obj.put (new demo(3) , "Lee");
        obj.put(new demo(4),"Shankar");
        System.out.println(obj);
    }
}