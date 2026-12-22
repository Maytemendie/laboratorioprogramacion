package laboratoriodepurador;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class conociendoArraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> nombres = new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		List<String> nombres =new ArrayList<>();
		
		nombres.add("eduardo");
		
		System.out.println(nombres.get(0));
		
		nombres.add("jaime");
		System.out.println("tenemos: " + nombres.size()+ "elementos");
		
		for (String nombre : nombres) {
			System.out.println(nombre);
		}
		
		System.out.println("\n");
		
		
	}

}
