package fundamentos;

import java.util.Scanner;

public class ExerciciosConceitosBasicos3 {

	public static void main(String[] args) {
try (/*Criar um programa que leia
		 *  o peso e a altura do usuário e imprima no console o IMC.
		 *   imc = peso / ( altura * altura )
		 */
		Scanner entrada = new Scanner(System.in)) {
			System.out.println("Digite o peso");
			double peso = entrada.nextDouble();
			System.out.println("Digite a altura");
			double altura = entrada.nextDouble();
			double IMC = peso / (altura*altura)*10000;
			System.out.println("IMC="+IMC);
		}
	
	
	
	
	
	
	
	
	}

}
