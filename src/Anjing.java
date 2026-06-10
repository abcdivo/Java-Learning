
public class Anjing {

	String nama;
	int umur;
	
	public Anjing(String n, int u) {
		nama=n;
		umur= u;
	}
	
	public void info() {
		System.out.println("nama anjingnya "+nama +"umurnya "+umur);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Anjing a = new Anjing("Gorilla ",13);
		Anjing b = new Anjing("Musang King ", 10);
		a.info();
		b.info();
	}

}
