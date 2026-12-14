package taskprime;

public class Student1{
	
	 int rollNo;
	    String name;
	    int age;

	    // Default Constructor
	    Student1() {
	        rollNo = 0;
	        name = "Unknown";
	        age = 0;
	    }

	    // Parameterized Constructor (2 parameters)
	    Student1(int r, String n) {
	        rollNo = r;
	        name = n;
	    }

	    // Parameterized Constructor (3 parameters)
	    Student1(int r, String n, int a) {
	        rollNo = r;
	        name = n;
	        age = a;
	    }

	    void display() {
	        System.out.println("Roll No: " + rollNo);
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	        System.out.println("----------------");
	    }

	    public static void main(String[] args) {

	    	Student1 s1 = new Student1();
	    	Student1 s2 = new Student1(101, "Aniket");
	    	Student1 s3 = new Student1(102, "Rahul", 22);

	        s1.display();
	        s2.display();
	        s3.display();
	    }
	
}
