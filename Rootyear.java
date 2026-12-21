package taskprime;

import java.util.Scanner;

public class Rootyear {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a year:=");
		int year=sc.nextInt();
		if(year%4==0)
		{
			System.out.println("is leap year");
		}
		else if(year%1==0)
		{
			System.out.println("is not leap year");
		}
	}
}
