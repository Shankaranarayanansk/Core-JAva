package Collections.List;
import java.util.Stack;
public class StackDem {
  public static void main(String[] args) {
    Stack <Integer> obj = new Stack<>();
    obj.push(89);
    obj.push(891);
    obj.push(892);
    obj.push(893);
    obj.push(894);
   System.out.println(obj);

   obj.pop();//lastWill be removed here
   System.out.println(obj);

   System.out.println(obj.peek());//topmost
   System.out.println(obj.search(891));//returns index



  }
}
