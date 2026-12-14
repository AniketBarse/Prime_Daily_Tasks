package taskprime;

import java.util.Scanner;

public class Checkcharcter {
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter A character ");
		 char ch = sc.next().charAt(0);
		
		if(ch>='A' && ch<='z')
		{
			System.out.println("character is uppercase");
		}
		else{
			System.out.println("character is lower case");
		}
			
		
	}

}
