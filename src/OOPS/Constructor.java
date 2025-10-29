package OOPS;

public class Constructor {
	int rol;
	String name;
   Constructor (int rol , String name)
   {
	   System.out.println("His name is " +name +" and his roll is "+rol);
   }
   public static void main(String args[])
   {
	   Constructor obj = new Constructor(12,"Shankar");
	   System.out.print(obj.name);
   }
}
