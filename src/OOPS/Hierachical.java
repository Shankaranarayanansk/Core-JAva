package OOPS;
//parent with n child 
class School
{
	void Student()
	{
		System.out.println("I am Student");
	}
	void Staff()
	{
		System.out.println("I am Staff");
	}
}
class Student extends School {
	 void Studentres()
	 {
		Student();
	 }
	 void study()
	 {
		 System.out.print("I am studying");
	 }
}
class Staff extends School
//here we can't get student method and we no need means use this type
{
	void Work()
	{
		Staff();
		
	}
	void teach()
	{
		System.out.print("We teach and shape at all");
	}
}
public class Hierachical {

	public static void main(String[] args) {
		Student ob = new Student();
		Staff ob1 = new Staff();
//		ob1.study();//get error
		ob1.Work();
		ob1.teach(); 
		ob.Staff();
        ob.study(); 

	}

}
