package Mustang;

import Audi.Wheel;

public class Seat {
	
public	int I=5000000;
public String N="Mustang car";

  public void Cardetails()
  {
	  System.out.println("Aniket is the owner of all the car");
	  Wheel W=new Wheel();
	  W.Buy();
	  System.out.println(W.B);
	  System.out.println(W.N);
	  System.out.println("Seat class contain Buy method ");
  }
  

}
