package taskprime;

import java.util.Scanner;

public class Multipalefive {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:=");
		int num=sc.nextInt();
		int mul=0;
		for(int i=1;i<=num;i=i+5)
		{
			System.out.println(i);
		}
	}
}
