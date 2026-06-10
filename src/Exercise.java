
public class Exercise {

	String title;
	String authors;
	
	static int totalBooks= 0;
	
	public Exercise(String title, String authors) {
		this.title=title;
		this.authors=authors;
		totalBooks++;
	}
	
	public static int getTotalbook() {
		return totalBooks;
	}
	
	public String getTitle() {
		return title;
	}
	
	public String getAuthor() {
		return authors;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Exercise e1 = new Exercise("Merdeka atau Mati","Tan Malaka");
		Exercise e2 = new Exercise("Perempuan Indonesia","R.A Kartini");
		
		System.out.println("Title : " + e1.getTitle() + ", Authors :" + e1.getAuthor());
		System.out.println("Title : " + e2.getTitle() + ", Authors :" + e2.getAuthor());
		System.out.println("Total Book = " +getTotalbook());
	}

}
