package klase;

import java.util.Scanner;

public class Main {
	public static void printPoint(Point p) {
		System.out.println("[" + p.x + ", " + p.y + "]");
	}
	
	public static void main(String[] args) {
		Point p1 = new Point(3, 5);
		Point p2 = new Point(1, 2);

		p1.x = p1.x + 1;
		p1.y = p1.y + 1;
		
		p1.increment();
	}
}
