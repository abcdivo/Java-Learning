package array;

public class TestArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arrayOne[] = new int[10];
		arrayOne[0] = 5;
		arrayOne[1] = 12;
		arrayOne[2] = 15;
		arrayOne[3] = 31;
		arrayOne[4] = 5;
		arrayOne[5] = 44;
		
		System.out.println(arrayOne[2]);
		
		for (int i=0; i <arrayOne.length; i++) {
			System.out.println(arrayOne[i]);
		}
		
		int arrayTwo[] = {23, 12, 4, 14, 25};
		
		System.out.println("Array Two is : " + arrayTwo.length);
		
	}

}
