package com.operators;

public class Arthmetic {
	

   public static void main(String[] args)
   {
	   int a=100;
	   int b=200;
	   System.out.println("Arthmetic operator examples");
	   System.out.println("Addition= "+ (a+b));
	   System.out.println("substraction= "+ (a-b));
	   System.out.println("multiplication ="+(a*b));
	   System.out.println("divsion="+(a/b));
	   System.out.println("modulus ="+(a%b));
	   
	   System.out.println("Prefix and example -------------------");
	   System.out.println("Original value = " + a);
       System.out.println("Post Increment = " + (a++));
       System.out.println("After Increment = " + a);
       System.out.println("Pre Increment = " + (++a));
       System.out.println("pre Decrement = " + (--a));
       System.out.println("Post Decrement = " + (a--));


       System.out.println("Postfix example------------------------");
       
      // System.out.println("Original value = " + b);
     // System.out.println("Post Increment = " + (b++));
       //System.out.println("After Increment = " + b);
       //System.out.println("Pre Increment = " + (++b));
       //System.out.println("Post Decrement = " + (b--));
       System.out.println("Relational operator --------------------------");
       System.out.println("Equal to = " + (a == b));
       System.out.println("Not Equal to = " + (a != b));
       System.out.println("Greater than = " + (a > b));
       System.out.println("Less than = " + (a < b));
       System.out.println("Greater than or Equal to = " + (a >= b));
       System.out.println("Less than or Equal to = " + (a <= b));
       
       System.out.println("----------------------------------");
            
       System.out.println(a < b && a > b);
       System.out.println(a > b || a < b);
       System.out.println(!(a < b));
	
   }

   }
   
