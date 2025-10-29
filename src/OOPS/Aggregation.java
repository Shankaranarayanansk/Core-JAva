package OOPS;

class Lib{
	Books ab;
	
	void BooksColl(Books ab)
	{
		this.ab = ab;
		System.out.print(ab.s2);
	}
}
class Books{
	String s1 = "Book1";
	String s2 = "Book2";
	String s3;
	String s4;
	Books(String s3,String s4) 
	{
	   this.s3 = s3;
	   this.s4 = s4;
	}
	
}
public class Aggregation {

	
	public static void main(String[] args) {
		Books obj = new Books("Shankar","LeoDass");//here both has separate object so works independently 
		System.out.print(obj.s4);
		System.out.println(obj.s1);
		Lib obj2 = new Lib();
		obj2.BooksColl(obj);
		

	}

}
