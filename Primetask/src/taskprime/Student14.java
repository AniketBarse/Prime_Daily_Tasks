package taskprime;

public class Student14 {
	
	int rollno;
	String name;
	double marks;
	
	Student14(int i,String N,double m)
	{
		rollno=i;
		name=N;
		marks=m;
	}
	public void display()
	{
		System.out.println(rollno);
		System.out.println(name);
		System.out.println(marks);
	}
	public static void main(String[] args) 
	{
		Student14 std=new Student14(104,"Aniket",85.5);
		std.display();
	}

}
