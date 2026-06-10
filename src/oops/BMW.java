package oops;

public class BMW extends Car{
	static String product = "BMW";

	
	public static void main(String[] args) {
		Car car = new Car();
		System.out.println(product);
		car.run();
	}

}