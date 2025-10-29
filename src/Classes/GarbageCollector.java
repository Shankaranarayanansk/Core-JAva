package Classes;

public class GarbageCollector {
    public void  finalize()
    {
        System.out.println("Garbage collected");
    }
    // void demo()
    // {
    //     GarbageCollector obj = new  GarbageCollector();//having obj inside method

    // }
   public static void main(String[] args) {
       GarbageCollector obj = new  GarbageCollector();
    //    obj = null;//nulling objects
    //  GarbageCollector obj2 = new GarbageCollector();
    //  obj2 = obj;//reassigning objects
    new GarbageCollector();//creatiing unreferenced objects
    // obj.demo();
       System.gc();
   }
}
