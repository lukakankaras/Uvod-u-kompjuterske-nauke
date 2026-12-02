package klase;

public class Point {
	// Atributi klase
	float x;
	float y;
	
	// Metodi klase
	public Point(float x, float y) {
		this.x = x;
		this.y = y;
	}
	
	void printPoint() {
		System.out.println("[" + x + ", " + y + "]");
	}
	
	void increment() { // this je objekat koji poziva ovaj metod
		this.x = this.x + 1;
		this.y = this.y + 1;
	}
}
