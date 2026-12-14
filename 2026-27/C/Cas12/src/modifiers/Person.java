package modifiers;

public class Person {
	String ime;
	String prezime;
	int godine;
	
	public Person(String ime, String prezime, int godine) {
		this.ime = ime;
		this.prezime = prezime;
		this.godine = godine;
	}
	
	private boolean prostBrojGodina() {
		for(int i = 2; i < godine; i++) {
			if(godine % i == 0) return false;
		}
		return true;
	}
	
	public void predstaviSe() {
		System.out.println(ime + " " + prezime);
		if(prostBrojGodina()) System.out.println("Imam prost broj godina");
	}
	
}
