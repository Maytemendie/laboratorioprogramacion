package laboratoriodepurador;

import java.util.Scanner;

public class Ej_6_36 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println('a'); 
		System.out.println('a' - 'a');
		System.out.println ('c' - 'a');
		System.out.println ('z' - 'a');
		
		Scanner sc = new Scanner (System.in); 
		System.out.println("Dame un caracter"); 
		char c = sc.next().charAt(0);
		System.out.println(c);
		System.out.println(c- 'a');
		
	}

}
