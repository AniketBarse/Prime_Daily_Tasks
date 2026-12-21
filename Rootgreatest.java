package taskprime;

import java.util.Scanner;

public class Rootgreatest {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a first number:=");
		int num=sc.nextInt();
		System.out.println("enter a second number:=");
	    int b=sc.nextInt();
	    if(num>b)
	    {
	    	System.out.println("number is greter");
	    }
	    else if(b>num)
	    {
	    	System.out.println("number is smaller");
	    }
	    
	}
}
