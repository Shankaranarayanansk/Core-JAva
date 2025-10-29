package OOPS;
class Vechicle{
	void cycle()
	{
		System.out.print("Two and Three Wheeler");
	}
	void cycle(int A, int B)
	{
		System.out.println( "Wheeler is "+(A+B));
	}
	void cycle(int A, int B, int C)
	{
		System.out.println("Wheeler is "+(A+B+C));
	}//method overload
	void hai()
	{
		System.out.println("Welcome to cycle world");
	}
}
class Road extends Vechicle{
	void hai()
	{
		super.hai();
		System.out.println("Cycle are high vaaga");
	}
}
public class Polymorhism {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vechicle ob = new Vechicle();
		Road ob1 = new Road();
		ob.cycle(3,4);
	    ob1.hai();

	}

}
