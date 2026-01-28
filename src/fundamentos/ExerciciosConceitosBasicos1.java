package fundamentos;

import java.util.Scanner;

public class ExerciciosConceitosBasicos1 {

	public static void main(String[] args) {
		// Criar um programa que leia a
				// temperatura em Fahrenheit e converta para Celsius.
				// F = C x 1,8 + 32. C= F / 1,8 +32
				// C = 5/9 (F – 32) formula correta
		Scanner entrada = new Scanner(System.in);
		
			System.out.println("Informte a temperatura Fº");
			double temF = entrada.nextDouble();
			double form = (temF - 32) / 1.8;

			System.out.println("A temperatura em Cº é :" + form);
	entrada.close();	
	}}