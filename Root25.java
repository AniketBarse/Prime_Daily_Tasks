package taskprime;

public class Root25 {
	
	int id;
	String name;
	double marks;
	
	public Root25 Student()
	{
		Root25 s=new Root25();
		s.id=101;
		s.name="Aniket";
		s.marks=95;
		return s;
	}
	public static void main(String[] args) 
	{
		Root25 obj=new Root25();
		Root25 root=obj.Student();
		System.out.println(root.id);
		System.out.println(root.name);
		System.out.println(root.marks);
	}

}
