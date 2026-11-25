package klase;

import java.util.Scanner;

public class Main {
	public static void stampajOsobu(Person p) {
		System.out.println("[" + p.ime + ", " + p.prezime + ", " + p.godine + ", " + p.zaposlen + "]");
	}
	
	public static void main(String[] args) {
		Person p = new Person();
		p.ime = "Marko";
		p.prezime = "Markovic";
		p.godine = 50;
		p.zaposlen = true;
		
		Person p2 = new Person();
		p2.ime = "Ana";
		
		p2.prezime = "Jankovic";
		p2.godine = 23;
		p2.zaposlen = false;
		
//		stampajOsobu(p);
		p.predstaviSe();
		p2.predstaviSe();
	}
}
