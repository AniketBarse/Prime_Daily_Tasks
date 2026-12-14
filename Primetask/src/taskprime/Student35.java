package taskprime;

public class Student35 {

	int rollno;
	String name;

	public void display() {
		System.out.println(rollno);
		System.out.println(name);
	}

	public static void main(String[] args) {
		Student35 s1 = new Student35();
		s1.rollno = 45;
		s1.name = "Aniket";

		Student35 s2 = new Student35();
		s2.rollno = 135;
		s2.name = "yash";

		s1.display();
		s2.display();

	}

}
