package laboratoriodepurador;

public class Ej_46_Diagonal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][] matriz = new int [5][5];
		System.out.println("Version 1 ");
		System.out.println("-------");
		
		for(int i=0; i<matriz.length; i++) {
			for(int j=0; j<matriz[i].length; j++) {
				if (i==j) {
					matriz[i][j] = 1;
					System.out.println("1");
					
				} else {
					matriz[i][j]= 0;
					System.out.println("0");
				}
			}
			
		}
		System.out.println();			
	}
	
}


