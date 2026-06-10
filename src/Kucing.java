
public class Kucing {
	String name ="Budi";
	String jenis ="Kampung";
	int umur = 3;
	
	public void bangun() {
		System.out.println(name +" terbangun");
	}
	
	public void tidur() {
		System.out.println(jenis +" tidur");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Kucing k = new Kucing();
		
		k.bangun();
		k.tidur();
	}
}


