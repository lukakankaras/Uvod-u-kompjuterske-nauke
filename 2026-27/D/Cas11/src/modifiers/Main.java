package modifiers;

public class Main {
	public static void main(String[] args) {
		Person p1 = new Person("Marko", "Markovic", 23);
		Person p2 = p1;
		
		p1.ime = "Janko";
		
		System.out.println(p1.ime);
		System.out.println(p2.ime);	
	}
}
