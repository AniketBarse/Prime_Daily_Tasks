package taskprime;

import java.util.Scanner;

public class Rootdoubledigit {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:=");
		int num=sc.nextInt();
		if(num>=0 && num<=9)
		{
			System.out.println("These is singal digit");
		}
		else if(num>=10 && num<=99 )
		{
			System.out.println("these is two digit number");
		}
		
	}

}
