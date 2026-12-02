package obnavljanje;

public class Person {
	static int pragPunoljetnosti = 18;
	static int brojLjudi = 0;
	
	String name;
	String surname;
	int age;
	boolean hasJob;
	
	public Person() {
		System.out.println("Konstruktor 0");
	}
	
	public Person(String name, String surname, int age) {
		System.out.println("Konstruktor 1");
		this.name = name;
		this.surname = surname;
		this.age = age;
		hasJob = false;
		sayHello();
	}
	
	public Person(String fullName, int age) {
		System.out.println("Konstruktor 2");
		String[] rijeci = fullName.split(" ");
		name = rijeci[0];
		surname = rijeci[1];
		this.age = age + 1;
		hasJob = false;
		
		brojLjudi += 1;
		sayHello();
	}

	// this -> odnosi se na objekat koji poziva metod
	void sayHello() {
		System.out.println("I am " + surname + " " + name + " and I am " + age + " years old");
	}
	
	static void informacije() {
		System.out.println("Ljudi ima " + brojLjudi + ", njihov prag punoljetnosti: " + pragPunoljetnosti);
	}
}
