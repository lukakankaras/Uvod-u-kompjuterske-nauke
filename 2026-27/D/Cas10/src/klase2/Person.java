package klase2;

public class Person {
	static int pragPunoljetnosti = 18;
	static int brojLjudi = 0;
	
	String ime;
	String prezime;
	int startost;
	boolean imaPosao;
	
	public Person(String imePrezime, int starost, boolean imaPosao) {
		String[] rijeci = imePrezime.split(" ");
		ime = rijeci[0];
		prezime = rijeci[1];
		this.startost = starost;
		this.imaPosao = imaPosao;
		
		brojLjudi += 1;
	}
	
	void predstaviSe() {
		System.out.println("Zdravo, ja sam " + this.prezime + " " + this.ime);
	}
	
	static void informacije() {
		System.out.println("Prag punoljetnosti za osobu je " + pragPunoljetnosti + ". Osoba ima " + brojLjudi);
	}
}
