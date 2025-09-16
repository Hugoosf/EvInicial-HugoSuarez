package evinicial;

import java.util.Scanner;

public class Metodos {
	
	
	public String[] anadirLib() {
		Scanner sc = new Scanner(System.in);
		String[] publicacion;
		publicacion = new String[100];
		System.out.print("¿Cuántos libros quieres añadir?");
		int numero = sc.nextInt();
		sc.nextLine();
		String[] libros;
		libros = new String[numero];
		for(int i = 0; i<numero; i++) {
			System.out.print("Añade un libro: ");
			
			libros[i] = sc.nextLine();
			
		}
		
		
		return libros;
		
	}
	
	public String[] anadirRev() {
		Scanner sc = new Scanner(System.in);
		String[] publicacion;
		publicacion = new String[100];
		System.out.print("¿Cuántas revistas quieres añadir?");
		int numero = sc.nextInt();
		sc.nextLine();
		String[] revistas;
		revistas = new String[numero];
		for(int i = 0; i<numero; i++) {
			System.out.print("Añade un libro: ");
			
			revistas[i] = sc.nextLine();
			
		}
		
		return revistas;
		
	}
	
	

}
