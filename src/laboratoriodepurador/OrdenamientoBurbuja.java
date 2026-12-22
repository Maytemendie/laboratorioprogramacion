package laboratoriodepurador;

import java.util.Arrays;

public class OrdenamientoBurbuja {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {6,5,3,1,8,7,2,4};
		System.out.println("el array desordenado: ");
		System.out.println(Arrays.toString(arr));
		
		for(int i=0; i<arr.length-1;i++) {
			for(int j=0; j<arr.length-1-i;j++) {
			System.out.println("Comparo " + arr[j] + " con " + arr[j+1]);
			if (arr[j]>arr[j+1]) {
				int aux=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=aux;
				
			}
		}
		System.out.println("El array ordenado: ");
		System.out.println(Arrays.toString(arr));
		}
	}
}
		
	


