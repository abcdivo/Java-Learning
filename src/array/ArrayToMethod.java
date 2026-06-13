package array;

public class ArrayToMethod {

	public static void FindMin (int arrayOne[]) {
		int min = arrayOne[0];
		
		for(int i=0; i<arrayOne.length; i++) {
			if (min>arrayOne[i]) {
				min = arrayOne[i];
			}
			
		}
		
		System.out.println("Array min adalah : " + min);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayToMethod atm = new ArrayToMethod();
		
		int dataArray[]= {21, 43, 22, 3, 55, 21};
		
		atm.FindMin(dataArray);
	}

}
