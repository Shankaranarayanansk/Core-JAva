package OOPS;
class Student {
	String name ;
	Address ab;
	Student(String name,Address ab)
	{
		this.name = name ;
		this.ab = ab;
	}
	void details()
	{
		System.out.println("No:"+ab.no +"Name"+name + "Street is : " +ab.street +"City is:"+ab.city);
	}
}
class Address{
	int no;
	String  street;
	String city ;
	Address(int no, String street,String city)
	{
		this.no = no;
		this.street = street;
		this.city = city;
	}
}
public class Composition {
	public static void main(String args[])
	{
		Student obj = new Student("Shankar",new Address(10,"Shanthi nagar ","Palayam"));//it is strong relation so it is composition
		Student obj1 = new Student("Sana",new Address(11,"Ghanthi nagar ","Palipalayam"));
		obj.details();
		obj1.details();//using inheritance will affect parent claa so we use like so 
	}

}
