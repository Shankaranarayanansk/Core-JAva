package OOPS;

public class Encapsulation {
    private int pass ;
    private String userName;
	public Encapsulation(int pass , String userName) {
		this.pass = pass;
		this.userName= userName;
	}
	public int geValue()
	{
		return pass;
	}
	public String  getUsername()
	{
		return userName;
	}
	public void setValue(int pass)
	{
		this.pass = pass;
	}
	public void setName(String userName)
	{
		this.userName = userName;
	}

	public static void main(String[] args) {
		Encapsulation obj = new Encapsulation(1234,"Shankar");
		System.out.print(obj.geValue());
		

	}

}
