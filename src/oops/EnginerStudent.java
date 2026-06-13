package oops;

public class EnginerStudent implements Student {

	
	public void displayName(String name) {
		
		
		System.out.println("Hello My name is : " + name );
	}

	
	public void getStudentNumber(String phone) {
		
		System.out.println("My Phone Number is : " + phone );
	}

	
	public void getStudentAddress(String address) {
		
		System.out.println("My Address is : " + address);
	}
	
	public void getUniversity() {
		System.out.println("My University is : " + Student.university);
	}

}
