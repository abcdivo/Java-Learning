
public class Students {

	String namaSiswa;
	String jenisKelamin;
	int umur;
	
	public Students(String namaSiswa, String jenisKelamin, int umur) {
		this.namaSiswa=namaSiswa;
		this.jenisKelamin=jenisKelamin;
		this.umur=umur;
	}
		
	public void info() {
		System.out.println("Halo " + namaSiswa + " yang " + jenisKelamin + " umur" + umur );
	}
		
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s = new Students("dani","laki-laki",23);
				s.info();

	}

}
