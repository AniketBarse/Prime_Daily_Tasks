package taskprime;

public class Returntypeexample {

	public void M1() {
		System.out.println("no return type ");
	}

	public int M2() {
		int i = 100;
		return i;
	}

	public double M3() {
		double d = 12.39;
		return d;
	}

	public String M4() {
		String name = "Aniket";
		return name;
	}

	public long M5() {
		long l = 45465659862629956l;
		return l;
	}

	public byte M6() {
		byte b = 115;
		return b;
	}

	public static void main(String[] args) {
		Returntypeexample obj = new Returntypeexample();
		obj.M1();
		System.out.println(obj.M2());
		System.out.println(obj.M3());
		System.out.println(obj.M4());
		System.out.println(obj.M5());
		System.out.println(obj.M6());

	}

}
