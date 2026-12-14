package taskprime;

public class staticmethod {

	static void addition(int a, int b) {
		int sum = a + b;
		System.out.println("Addition=" + sum);
	}

	public void sub(int a, int b) {
		int sub = a - b;
		System.out.println("sub= " + sub);
	}

	public void mul(int a, int b) {
		int mul = a * b;
		System.out.println("mul= " + mul);
	}

	public void div(int a, int b) {
		int div = a / b;
		System.out.println("div= " + div);
	}

	public void modulus(int a, int b) {
		int modulus = a % b;
		System.out.println("modulus= " + modulus);
	}

	public static void main(String[] args) {
		staticmethod s1 = new staticmethod();
		s1.addition(5, 41);
		s1.sub(40, 50);
		s1.mul(5, 4);
		s1.div(8, 2);
		s1.modulus(8, 3);
	}

}
