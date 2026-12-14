package taskprime;

public class Returntype {
	
	public double Root()
	{
		Double d=125.43;
		return d;
	}
	
	public static void main(String[] args)
	{
		Returntype R=new Returntype();
		Double d=R.Root();
		System.out.println(d);
	
	}

}
