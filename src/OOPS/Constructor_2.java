package OOPS;
class Ai {
	Ai()
	{
		System.out.println("I'm from Class A constructor");
	}
	Ai(int a)
	{
		this();
		System.out.println("I'm from Class A parametrized constructor");

	}
	void hello()
	{
		System.out.println("I'm from Class A method");
	}
}
class B extends Ai
{
	B()
	{
		super(02);//calls  parametrized constructor
//		super(20);//we can't call super in mid or last only in begin 
		System.out.println("I'm from Class B constructor");

	}
}
public class Constructor_2 {
	public static void main(String args[])
	{
		B obj = new B();
	}

}
