package laboratoriodepurador;

import java.util.Arrays;
import java.util.Scanner;

public class arrayInfinito {

static void mostrarMenu();
	System.out.println("elige una opcion");
	System.out.println("1-insetrar elemento");
	System.out.println("2-mostrar array");
	System.out.println("3-salir");
	
static int[] redimensionarArray(int[] numeros) {
	int[] arr = new int[numeros.length+numeros.length/2];
	for (int i=0)
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] numeros= new int[5];
		int espaciosOcupados=0;
		int opcion;
		do {
				mostrarMenu();
				opcion=sc.nextInt();
				switch(opcion) {
				case 1 :
					System.out.println("dame un numero entero");
					int num=sc.nextInt();
					if(espaciosOcupados>=numeros.length)
					numeros[espaciosOcupados]=num;
					espaciosOcupados++;
					break;
				case 2 :
					System.out.println(Arrays.toString(numeros) + "\n");
					break;
				case 3: 
					System.out.println("hasta la proxima!!");
				}				
		}while (opcion !=3);		
	}

}
