package zadatak;

public class Main {
	public static void printVec(Vector v) {
		System.out.println("(" + v.x + " " + v.y + ")");
	}
	
	public static void main(String[] args) {
		Vector v1 = new Vector(1, 2);
		printVec(v1);

		Vector v2 = new Vector();
		printVec(v2);
		
		Vector v3 = new Vector(3);
		printVec(v3);
		
		v1.add(v3);
		printVec(v1);
		
		v1.scale(0.5f);
		printVec(v1);
		
		Vector v4 = Vector.sum(v1, v3);
		printVec(v4);
	}
}
