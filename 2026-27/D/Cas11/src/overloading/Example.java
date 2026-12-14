package overloading;

public class Example {
	
	public static float sabiranje(int a, float b) {
		System.out.println("Prva verzija");
		return a + b;
	}
	
	public static double sabiranje(double a) {
		System.out.println("Druga verzija");
		return a + a;
	}
	
}
