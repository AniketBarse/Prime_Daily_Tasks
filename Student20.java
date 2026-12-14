package taskprime;

public class Student20 {

	int id;
	String name;
	int age;

	public void display() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
		System.out.println("---------------------------------");
	}

	public static void main(String[] args) {
		Student20 s1 = new Student20();
		s1.id = 170230;
		s1.name = "Aniket";
		s1.age = 25;

		Student20 s2 = new Student20();
		s2.id = 14569;
		s2.name = "yash";
		s2.age = 21;

		Student20 s3 = new Student20();
		s3.id = 179230;
		s3.name = "suhani";
		s3.age = 22;

		s1.display();
		s2.display();
		s3.display();

	}

}
