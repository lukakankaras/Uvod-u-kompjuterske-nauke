package modifiers;

public class Main {

	public static void povecaj(int x) {
		x = x + 1;
	}
	
	public static void povecaj(Person p) {
		// p.godina += 1;
		p = new Person("Janko", "Jankovic", 30);
	}
	
	public static void main(String[] args) {
		/*
		 * int a = 1; povecaj(a); System.out.println(a);
		 */
		
		Person a = new Person("Marko", "Markovic", 20);
		povecaj(a);
		System.out.println(a.godine);
		
		
		// Access modifiers
		// public, private, default, protected
		/*
		 * Person p = new Person("Marko", "Markovic", 23);
		 * 
		 * p.predstaviSe();
		 */	
	
		/*
		 * String s1 = "Marko"; String s2 = s1;
		 * 
		 * s2 = "Janko";
		 * 
		 * System.out.println(s1); System.out.println(s2);
		 */
		
		/*
		 * Person p1 = new Person("Marko", "Markovic", 23); Person p2 = p1;
		 * 
		 * p2.ime = "Luka";
		 * 
		 * System.out.println(p1); System.out.println(p2);
		 */		
		/*
		 * String s2 = new String("Marko");
		 * 
		 * if(s1.equals(s2)) { System.out.println("Isti stringovi"); } else {
		 * System.out.println("Nijesu isti stringovi"); }
		 */
	}
}









