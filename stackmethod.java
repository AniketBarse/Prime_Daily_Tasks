package taskprime;

public class stackmethod {

	static {
		System.out.println("static 1");
	}
	static {
		System.out.println("ststic 2");
	}
	static {
		System.out.println("static 3");
	}
	static {
		System.out.println("static 4");
	}
	{
		System.out.println("non static 1");
	}
	{
		System.out.println("non static 2");
		
	}
	{
		System.out.println("non static 3");
	}
	public static void main(String[] args) 
	{
		System.out.println("hi hello everyone ");
		stackmethod  std=new stackmethod();
		System.out.println("all block are run");
	}
}
