package evinicial;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		Metodos biblio = new Metodos();
		
		
		String[] publilibro = null;
		String[] publirevis = null;
		
		
		
		System.out.println("Elige una opción: \n1-Añadir libro \n2-Añadir revista \n3-Listar publicaciones\n");
		
		int option = sc.nextInt();
		
		do {
			switch(option) {
			
			case 1:
				
				publilibro = biblio.anadirLib();
				
				
				
				
				
				
				
				break;
				
			case 2:
				
				publirevis = biblio.anadirRev();
				
				
				
				break;
				
			case 3:
				
				int longitud = publilibro.length + publirevis.length;
				String[] publicaciones = new String[longitud];
				
				 boolean siguiente = false;
				 int j = 0;
				 int h = 0;
				 int k = 0;
				for (int i = 0; i < publilibro.length; i++) {
					  
					if(j>publilibro.length) {
						siguiente = true;
					}
					
					if(siguiente == false) {
						j++;
						
						publicaciones[i] = publilibro[h];
						h++;
						
						
						
						
					}else {
						publicaciones[i] = publilibro[k];
						h++;
						
					}
					
				}
				
				String leer = Arrays.toString(publicaciones);
				
				
				break;
			
			default:
				
				break;
			
			
			}
			
			
			System.out.println("Elige una opción: \n1-Añadir libro \n2-Añadir revista \n3-Listar publicaciones\n");
			option = sc.nextInt();
			
			
		}while(option != 4);
		
		
		
		
		
		
	}

}
