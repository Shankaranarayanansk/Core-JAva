package Package2;

import Programs.String;

public class Hi1 extends Hello {
    public static void main(String args[])
    {
    	Hello obj = new Hello();	
    	System.out.println(obj.a);
    	System.out.print(obj.s1);
    	Hi1 obj2 = new Hi1();
    	obj2.Sts();
    	obj.msg();
    }
}
