package taskprime;

import java.util.Scanner;

public class Neagtivenumber {
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:=");
		int i=sc.nextInt();
		
		if(i<=0)
		{
			System.out.println("number is negative");
		}
		else if(i>=0)
		{
			System.out.println("number is positive");
		}
		
	}

}
