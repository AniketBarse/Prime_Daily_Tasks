package taskprime;

public class Student11 {
	int rollono;
	String name;
	int id;
	
	Student11()
	{
		rollono=101;
	    name="Aniket";
	    	id=170230;    	
	   
	}
 	public void display()
	{
		System.out.println(rollono);
		System.out.println(name);
		System.out.println(id);
	}
 	public static void main(String[] args) 
 	{
 		Student11 std=new Student11();
 		std.display();
	}
	

}
