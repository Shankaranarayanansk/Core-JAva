package Collections.List; 
import java.util.Vector;
public class VectorDem {
  public static void main(String[] args) {
    Vector <Integer> obj1 = new Vector<>();
    obj1.addElement(80);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    obj1.addElement(800);
    System.out.println(obj1);
  
    System.out.println(obj1.elementAt(1));
    
    System.out.println(obj1.capacity());

  }
    
}
