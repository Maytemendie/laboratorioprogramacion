package laboratoriodepurador;

import java.util.Arrays;

public class ej_6_xx_copiararray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] notas = {1, 2, 3, 6, 7, 9, 10};
		int [] notasCopia; 

		notasCopia = new int [notas.length]; 
		for (int i = 0; i<notas.length; i++) {
			notasCopia[i] = notas [i];
		}
		for (int i = 0; i<notasCopia.length; i++) {
			if (notasCopia[i] == 3) {
				notasCopia[i] = 8; 
			}
		}
	System.out.println("Notas original: " + Arrays.toString(notas));
	System.out.println("notas copia:" + Arrays.toString(notasCopia));
			
			
		}
		

	}

