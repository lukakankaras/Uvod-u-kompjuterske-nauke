public class Main {
	public static void main(String[] args) {
//		char[] niz1 = {'H', 'e', 'l', 'l', 'o', '\0'};
//		char[] niz2 = {' ', 'w', 'o', 'r', 'l', 'd'};
		String s1 = "Hello";
		String s2 = new String("Hello world");
		
		if(s1.equals(s2)) {
			System.out.println("Jednaki su");	
		}
		else {
			System.out.println("Nijesu jednaki");
		}
		
		String s = "prva druga treca rijec";
		
		String[] rijeci = s.split(" ");
		
		for(int i = 0; i < rijeci.length; i++) {
			System.out.println(rijeci[i]);
		}
	}
}
