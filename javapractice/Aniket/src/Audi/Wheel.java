package Audi;

import BMW.Gear;

public class Wheel
{
  public  int B=10000000;
  public  String N="Audi car";
		   
	   public void Buy()
	   {
	     System.out.println("Aniket want to buy a new car Audi");
	     Gear G=new Gear();
	     G.Sell();
	     System.out.println(G.p);
	     System.out.println(G.name);
	     System.out.println("Wheel class conatin Sell method");
	     
	   }
}
