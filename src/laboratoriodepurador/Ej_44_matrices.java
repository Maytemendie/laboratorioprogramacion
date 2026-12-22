package laboratoriodepurador;

import java.util.Arrays;

public class Ej_44_matrices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] matriz = new int[5] [3];
		System.out.println("Numero " + " Cuadrado " + " Cubo ");
		for (int i=0; i < matriz.length; i++) {
			int num = i + 1; 
			matriz[i][0] = num;
			matriz[i][1] = num*num;
			matriz[i][2]= num*num*num;}
			
		for(int[] fila: matriz) {
				for (int casilla: fila ) {
					System.out.print(casilla + "\t");
					
				}
				System.out.println();
			}
			}
		}
	


