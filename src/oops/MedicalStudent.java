package oops;

public class MedicalStudent implements Student {

	
public void displayName(String name) {
		
		System.out.println("Hello My name is : " + name );
	}

	
	public void getStudentNumber(String phone) {
		
		System.out.println("My Phone Number is : " + phone);
	}

	
	public void getStudentAddress(String address) {
		
		System.out.println("My Address is : " + address);
	}
	
	public void getUniversity() {
		System.out.println("My University is : " + Student.university);
	}
	
	public static void main(String [] args) {
		
		MedicalStudent ms = new MedicalStudent();
		EnginerStudent es = new EnginerStudent();
		
		ms.displayName("Divo Qodratullah");
		ms.getStudentNumber("082173191420");
		ms.getStudentAddress("Tanah Abang");
		ms.getUniversity();
		
		System.out.println("=============================");
		
		es.displayName("Auliya Sholekhah");
		es.getStudentNumber("082112138412");
		es.getStudentAddress("Bekasi");
		es.getUniversity();
	}
}
