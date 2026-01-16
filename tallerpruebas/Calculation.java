package tallerpruebas;

public class Calculation {
	public static int findMax(int arr[]) {
		int max = 0;
		for(int i=0; i<arr.length;i++) {
			if(i==0) {
				max = arr[i];
			}
			if(max<arr[i])
				max=arr[i];
		}
		return max;
	}
}