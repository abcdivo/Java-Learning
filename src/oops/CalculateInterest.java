package oops;

public class CalculateInterest {

	public static void main(String[] args) {
		BankRakyatIndonesia bri = new BankRakyatIndonesia();
		BankNegeraIndonesia bni = new BankNegeraIndonesia();
		BankSyariah bsi = new BankSyariah();
		
		System.out.println(bri.getInterest());
		System.out.println(bni.getInterest());
		System.out.println(bsi.getInterest());
	}

}
