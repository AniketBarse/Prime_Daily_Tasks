package taskprime;

public class Student40 {

	int id;
	String name;
	{
		id=170230;
		name="Aniket";
		System.out.println("instant intialization block");
				
	}
	void  dispaly()
	{
		System.out.println("Student40="+ id);
		System.out.println("Student40="+name);
	}
	public static void main(String[] args) 
	{
		Student40 std=new Student40();
		std.dispaly();
	}
}
