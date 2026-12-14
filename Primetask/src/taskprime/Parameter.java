package taskprime;

public class Parameter {
	
	public void diplaydetails(int i,String name,long l)
	{
		System.out.println(i);
		System.out.println(name);
		System.out.println(l);
	}
	public void adddetails(String N,double d,byte b)
	{
		System.out.println(N);
		System.out.println(d);
		System.out.println(b);
	}
	public static void main(String[] args) 
	{
		Parameter  P=new Parameter();
		P.diplaydetails(45,"Aniket",454865689587956l);
		double d=78.77;
		byte b=115;
		P.adddetails("Yash",d,b);
	}

}
