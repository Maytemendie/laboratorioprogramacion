package laboratoriodepurador;

public class ConociendoLasMatrices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matriz = new int[10] [10];
	
		for (int f=0; f <matriz.length; f++) {
			System.out.println("fila "+ (f+1));
			for (int c=0; c < matriz[0].length; c++) {
				System.out.println("columna " + (c+1));
				}
			System.out.println();
		}
	}

}
