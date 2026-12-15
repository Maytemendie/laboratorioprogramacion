package laboratoriodepurador;

import java.util.Scanner;

public class ej_6_31 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String[] nombres = {"Paco", "Ana", "Pepe", "Juan", "Carlos", "Laura"}; 
		System.out.println ("dime un nombre"); 
		String buscado = sc.nextLine();
		int posicion = - 1; 
		for (int i = 0; i< nombres.length; i++) {
			if (nombres[i].equalsIgnoreCase(buscado)) {
				posicion = i;
				break;
			}
		}
			if (posicion != - 1) {
				System.out.println ("El nombre esta el la posicion " + (posicion + 1)); 
			} else {
				System.out.println ("el nombre no esta en el array");
			}
			sc.close();
		}
	}










