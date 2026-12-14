package taskprime;

public class Complex {
	
	int i;
	String name;	
	
	
	
	Complex(int A,String N)
	{
		i=A;
		name=N;
	}


public void display()
{
	
	System.out.println("complex number="+i+" "+name);
	System.out.println(i);
	System.out.println(name);
	
}
public static void main(String[] args)
{
	Complex c=new Complex(10,"Aniket");
	c.display();
}

}
