package oops;

public class ChildAdditional extends Additional {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildAdditional ca = new ChildAdditional();
		ca.AddValue(1, 2);
		ca.AddValue(1, 2, 3);
		
		double d = ca.AddValue(11.11, 22.22, 33.33);
		System.out.print(d);
	}

}
