package overloading;

public class Test {
	
	int max(int a, int b) {
		System.out.println("Prva verzija max");
		if(a >= b) return a;
		return b;
	}
	
	float max(float a, float b, float x) {
		System.out.println("Druga verzija max");
		if(a >= b) return a;
		return b;
	}

}
