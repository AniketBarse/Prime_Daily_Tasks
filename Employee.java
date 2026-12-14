package taskprime;

public class Employee {
	
	int id;
	String name;
	int age;
	
	
	Employee()
	{
		id=5001;
		name="Yash";
		age= 25;
	}
	
	Employee(int i,String N)
	{
		id= i;
		name =N;
	}
	
	Employee(int i,String N,int A)
	{
		id=i;
		name=N;
		age= A;	
				
	}
	public void display()
	{
		System.out.println("Employee Id "+ id);
		System.out.println("Employee name"+name);
		System.out.println("Employee age"+ age);
	}
	public static void main(String[] args)
	{
		Employee emp1=new Employee();
		Employee emp2=new Employee();
		Employee emp3=new Employee();
		
		emp1.display();
		emp2.display();
		emp3.display();

		
	}

}

