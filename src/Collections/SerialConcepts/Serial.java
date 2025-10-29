package Collections.SerialConcepts;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Demo1 implements Serializable//maker interface 
{
    String name = "Shankar";
    int pass = 1234;
}
public class Serial {
  public static void main(String[] args) throws Exception{
     Demo1 obj  = new Demo1();
     //Serialize
     FileOutputStream F = new FileOutputStream("Demo1.ser");//file create in default
     ObjectOutputStream f2 = new ObjectOutputStream(F);//stores byte in F
     f2.writeObject(obj);


     //Deserialize
     FileInputStream f3 = new FileInputStream("Demo1.ser");
     ObjectInputStream f4 = new ObjectInputStream(f3);
     Demo1 objnew = (Demo1)f4.readObject(); 

     //using instanceOf
    //  System.out.println(objnew instanceof Demo1);
    
    System.out.println(objnew.name); 
  }
}
