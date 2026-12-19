package taskprime;

public class Root39 {
	
	static {
		
		int id=1000;
		String name="Aniket";
		double salary=450000.20;
		System.out.println(id);
		System.out.println(name);
		System.out.println(salary);
	}
	public void M1()
	{
		System.out.println("these is static block example");
	}
	public static void main(String[] args)
	{
		System.out.println("main method");
		Root39 r=new Root39();
		r.M1();
	}

}
