package taskprime;

import java.util.Scanner;

public class GreaterThan {
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:=");
		int i=sc.nextInt();
		if(i>=100)
		{
			System.out.println("number is greater than 100");
		}
		else
		{
			System.out.println("number is less than 100");
		}
	}

}
