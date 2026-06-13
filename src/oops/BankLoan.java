package oops;

public class BankLoan implements InterfaceBank{
	private String name;
	private int age;
	private int amout;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setAge(int age) {
		if (age<=17 || age>=70) {
			System.out.println("Umur tidak sesuai ketentuan");
		}
		this.age = age;
	}
	
	public void setAmout(int amout) {
		if (amout<1000 || amout>1000000) {
			System.out.println("Amout tidak sesuai ketentuan");
		}
		this.amout = amout;
	}
	
	public String getName() {
		return name;
	}
	
	public int getAge() {
		return age;
	}
	
	public int getAmout() {
		return amout;
	}
}
