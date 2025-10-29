package OOPS;
abstract class Bank{
	abstract void Loan();
	abstract void Account();
	void atm()
	{
		
	}
}
class Home extends Bank
{ 
	void Account()
	{
		System.out.print("Home Saving account");
	}
	void Loan()
	{
		System.out.print("Home Loan implemented");
	}
}
class Education  extends Bank
{
	void Loan()
	{
		System.out.println("Education Saving account");
	}
	void Account()
	{
		System.out.println("Education Loan Created");
	}
}
public class Abstraction {

	public static void main(String[] args) {
		Home ob1 = new Home();
		Education ob2 = new Education();
		ob2.Account();
		ob1.Loan();

	}

}
