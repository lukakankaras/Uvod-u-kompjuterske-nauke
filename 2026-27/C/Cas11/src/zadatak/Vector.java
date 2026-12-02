package zadatak;

public class Vector {
	float x;
	float y;
	
	public Vector() {
		x = 0;
		y = 0;
	}
	
	public Vector(float x, float y) {
		this.x = x;
		this.y = y;
	}
	
	public Vector(float val) {
		x = val;
		y = val;
	}
	
	void add(Vector other) {
		x += other.x;
		y += other.y;
	}
	
	void scale(float val) {
		x *= val;
		y *= val;
	}
	
	static Vector sum(Vector v1, Vector v2) {
		Vector result = new Vector(v1.x + v2.x, v1.y + v2.y);
		return result;
	}
}
