package overloading;

public class Person {
	String ime;
	String prezime;
	
	public Person() {
		System.out.println("Prazan konstruktor");
	}
	
	public Person(String ime, String prezime) {
		System.out.println("Prvi konstruktor");
		this.ime = ime;
		this.prezime = prezime;
	}
	
	public Person(String fullname) {
		System.out.println("Drugi konstruktor");
		String[] rijeci = fullname.split(" ");
		ime = rijeci[0];
		prezime = rijeci[1];
	}
}
