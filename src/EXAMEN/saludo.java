package EXAMEN;

import java.util.Scanner;

public class saludo {
	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		
		System.out.println("Buenos días Ceinmark, soy Diego\n"
				+ "\n"
				+ "Introduce un número para averiguar si es primo o no: \n"
				+ "");
		int num=input.nextInt();
		System.out.println("Es primo");
		
		System.out.println("ARCHIVO modicado con la primera rama");
	}
}
