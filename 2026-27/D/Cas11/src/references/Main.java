package references;

public class Main {

	public static void main(String[] args) {
		String s1 = "abc";
		String s2 = new String("abc");
		
		if(s1 == s2) {
			System.out.println("Isti su");
		}
	}

}
