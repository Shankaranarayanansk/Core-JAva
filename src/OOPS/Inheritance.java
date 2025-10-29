package OOPS;
class Display
{
	int a = 10;
	Display()
	{
		System.out.print("It is parent constructor");
	}
	void show()
  {
	System.out.print("Display the view");
  }
}
class User1 extends Display
{
	User1()
	{
		System.out.print("Child Constructor");
	}
	void welcome()
	{
		show();
		System.out.print(a);
	}
}
class User2 extends User1{
	void Memo()
	{
		System.out.println("It is user2");
		welcome(); 
	}
}

public class Inheritance {
    public static void main(String args[])
    {
//    	User1 ob = new User1();
//    	ob.welcome();
    	User2 ob = new User2();
//    	ob.Memo();
    	ob.show();
    }
}
