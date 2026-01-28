package fundamentos;

import java.util.Scanner;

public class ExerciciosConceitosBasicos2 {

	public static void main(String[] args) {
try (//Criar um programa que leia a temperatura
				// em Celsius e converta para Fahrenheit.
		//°F = (°C x 1,8) + 32
		Scanner entrada = new Scanner(System.in)) {
			System.out.println("Diga a temperatura em Cº");
			double Cels = entrada.nextDouble();
			double Fahren = (Cels *1.8) + 32 ;
System.out.println(Fahren);
		}
	}

}
