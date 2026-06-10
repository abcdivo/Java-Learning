package oops;

public class Additional {
	
	public void AddValue(int a, int b) {
		int c = a + b;
		System.out.println("additional is "+c);
	}
	
	public void AddValue(int a, int b, int c) {
		int d = a + b - c;
		System.out.println("additional is " +d);
	}
	
	public double AddValue(double a, double b, double c) {
		double d = a + b + c;
		return d;
	}

}
