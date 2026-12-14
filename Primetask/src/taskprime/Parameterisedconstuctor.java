package taskprime;

public class Parameterisedconstuctor {

	int i;
	String name;
	int age;

	Parameterisedconstuctor(int id, String N, int A) {
		i = id;
		name = N;
		age = A;
	}

	public void display() {
		System.out.println("int id:" + i);
		System.out.println("String N:" + name);
		System.out.println("int age:" + age);
	}

	public static void main(String[] args) {
		Parameterisedconstuctor p = new Parameterisedconstuctor(100, "Rahul", 25);
		p.display();
	}
}
