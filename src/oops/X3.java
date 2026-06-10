package oops;

public class X3 extends BMW {
	
	static String models = "X3";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BMW bmw = new BMW();
		System.out.println("Models is " + models);
		System.out.println("Brand is " + BMW.product);
		System.out.print("Behavior is ");
		bmw.run();

	}

}
