package taskprime;

public class Student2o {
	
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
		Student2o s1 = new Student2o();
		s1.id = 170230;
		s1.name = "Aniket";
		s1.age = 25;

		Student2o s2 = new Student2o();
		s2.id = 14569;
		s2.name = "yash";
		s2.age = 21;

		Student2o s3 = new Student2o();
		s3.id = 179230;
		s3.name = "suhani";
		s3.age = 22;

		s1.display();
		s2.display();
		s3.display();

	}

}


}
