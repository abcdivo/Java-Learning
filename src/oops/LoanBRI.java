package oops;

public class LoanBRI extends BankLoan {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		BankLoan bl = new BankLoan();
		
		bl.setName("Divo Qodratullah");
		bl.setAge(28);
		bl.setAmout(1500);
		
		System.out.println("My Name is : " + bl.getName());
		System.out.println("My Age is : " + bl.getAge());
		System.out.println("Amout is : " + bl.getAmout());
	}

}
