package taskprime;

public class Root16 {

	int rollno;
	String name;
	double marks;

	Root16() {
		rollno = 101;
		name = "Aniket";
		marks = 85;

	}

	Root16(int r, String N) {
		rollno = r;
		name = N;
	}

	Root16(int a, String b, double c) {
		rollno = a;
		name = b;
		marks = c;
	}

	public static void main(String[] args) {
		Root16 r = new Root16();
		System.out.println(r.rollno);
		System.out.println(r.name);
		System.out.println(r.marks);
		// (second Constructor)
		Root16 p = new Root16(102, "yash");
		// (3 Constructor)
		Root16 q = new Root16(103, "Nilesh", 95);
	}
}
