package taskprime;

public class Calculaterexample {
	
	public int Add(int i, int j)
	{
		int addition = i+j;
		return addition;
	}
	
	public int sub(int a ,int b)
	{
		int sub = a-b;
		return sub;
	}
	
	public int div( int p, int q)
	{
		int div=p/q;
		return div;
	}
	public int mul(int r, int s)
	{
		int mul=r*s;
		return mul;
	}
	
	public static void main(String[] args) 
	{
		Calculaterexample calculater= new Calculaterexample();
		int Add=calculater.Add(100,200);
		System.out.println("addition of two numbers : "+Add);
		int sub=calculater.sub(500,200);
		System.out.println("substraction od two number :"+sub);
		int div=calculater.div(300,150);
		System.out.println("divsion of two numbers :"+ div);
		int mul=calculater.mul(20,40);
		System.out.println("multiplication of two numbers:"+mul);
	}


}
