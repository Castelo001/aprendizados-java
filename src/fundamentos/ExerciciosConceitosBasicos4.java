package fundamentos;

import java.util.Scanner;

public class ExerciciosConceitosBasicos4 {

	public static void main(String[] args) {
/*Criar um programa que leia um valor e apresente os 
	 * resultados ao quadrado e ao cubo do valor.
	 * 
	 * 
	 */
	Scanner entrada = new Scanner(System.in);
	{
		System.out.println("informe um numero: ");
		double valor = entrada.nextDouble();
		double quadrado =  Math.pow(valor, 2);
		double cubo =  Math.pow(valor, 3);
			System.out.println("Ao quadrado é:" + quadrado);	
			System.out.println("Ao cubo é:" + cubo);
	}	
	
	
	entrada.close();
	}

}
