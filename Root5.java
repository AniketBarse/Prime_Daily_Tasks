package taskprime;

import java.util.Scanner;

public class Root5 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:=");
		int num=sc.nextInt();
		if(num%5==0)
		{
			System.out.println("number is divisibale by 5");
		}
		else if(num%5!=0)
		{
			System.out.println("number is not divisibale by 5");
		}
	
	}
}
