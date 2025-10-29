package OOPS;
interface UPI
{
	int a =10;//no declarations
	void Link();
}
interface Banks
{
	void account();
}
interface transcation extends Banks
{
	void pay();
	void send();
}
class Free{
	void claim()
	{
		System.out.print("You had 60 rupees as reward");
	}
}
class A  extends Free implements transcation,UPI{
	public void pay()
	{
		System.out.print("Paayment done");
	}
	public void send()
	{
		System.out.print("Debited");

	}
	public void account()
	{
		System.out.print("Activated");

	}
	public void Link()
	{
		claim();
	}
	
}
public class Interface {
	public static void main(String[] args) {
		A ob = new A();
		ob.pay();
		ob.account();
		ob.claim();
		ob.Link();
		

	}

}
