package taskprime;

public class Instanceblock {
	
	 static {
	        System.out.println("1. Static Block");
	    }

	    // Instance Block
	    {
	        System.out.println("2. Instance Block");
	    }

	    // Constructor
	    Instanceblock() {
	        System.out.println("3. Constructor");
	    }

	    public static void main(String[] args) {

	        System.out.println("4. Main Method");

	        Instanceblock obj1 = new Instanceblock();

	        Instanceblock obj2 = new Instanceblock();
	    }
	

}
