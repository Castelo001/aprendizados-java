package atividadeControle;

import java.util.Scanner;

public class AtividadeUm {

	public static void main(String[] args) {
		/*
		 * System.out.println("Digite um numero: ");
		int numero = scanner.nextInt();

		if (numero >= 0 && numero <= 10) {
			if (numero % 2 == 0) {
				System.out.println("O numero " + numero + " está entre 0 e 10 e é um par.");
			} else {
				System.out.println("O numero " + numero + " está entre 0 e 10 mas não é um par.");
			}
		} else {
			System.out.println("O numero " + numero + " não está entre 0 e 10.");
		}
		scanner.close();
		 * 
		 * 1. Criar um programa que receba um número e verifique se
		 *  ele está entre 0 e 10 e é par; REposta a cima
		 */
// Lembrar sempre de quebrar a proposta em vários códigos para 
		//procurar facilitar o trabalho.
		Scanner entrada = new Scanner(System.in);
		System.out.println("informe um numero");
		int Nmr = entrada.nextInt();
		if (Nmr >= 0 && Nmr <= 10)
		if(Nmr % 2 == 0) {
		System.out.println("O numero é par e está entre 0 e 10 ->" + Nmr);
		} else {
			System.out.println("O numero está entre 0 e \n 10 mas não é Par " + Nmr);
		}else {
			System.out.println("O numero é inválido " + Nmr);
		}

		entrada.close();
	}

}
