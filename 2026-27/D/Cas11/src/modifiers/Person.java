package modifiers;

public class Person {
	public String ime;
	private String prezime;
	private int godine;
	private boolean imaPosao;
	
	public Person(String ime, String prezime, int godine) {
		this.ime = ime;
		this.prezime = prezime;
		this.godine = godine;
		imaPosao = false;
	}
	
	private boolean imamLiProstBrojGodina() {
		for(int i = 2; i < godine; i++) {
			if(godine % i == 0) return false;
		}
		return true;
	}
	
	public void predstaviSe() {
		System.out.println("Ja sam " + ime + " " + prezime + " i imam " + godine + " godina.");
		if(imamLiProstBrojGodina()) System.out.println("Imam prost broj godina");
	}
	
	public String getIme() {
		return ime;
	}
}
