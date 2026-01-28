package atividadeControle;

import java.util.Scanner;

public class AlexControleCondicional02 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite o primeiro numero: ");
		int numero01 = entrada.nextInt();
		System.out.println("Digite o segundo numero: ");
		int numero02 = entrada.nextInt();
		System.out.println("Digite o terceiro numero: ");
		int numero03 = entrada.nextInt();

		if (numero01 == numero02 || numero01 == numero03 || numero02 == numero03) {
			System.out.println("Informe numeros diferentes");

		} else {
			int maior, medio, menor;

			if (numero01 > numero02 && numero01 > numero03) {
				maior = numero01;
				if (numero02 > numero03) {
					medio = numero02;
					menor = numero03;
				} else {
					medio = numero03;
					menor = numero02;
				}
			} else if (numero02 > numero01 && numero02 > numero03) {
				maior = numero02;
				if (numero01 > numero03) {
					medio = numero01;
					menor = numero03;
				} else {
					medio = numero03;
					menor = numero01;
				}
			} else {
				maior = numero03;
				if (numero01 > numero02) {
					medio = numero01;
					menor = numero02;
				} else {
					medio = numero02;
					menor = numero01;
				}
				System.out.printf("Os valores em ordem decrescente são: %d, %d, %d.\n ", maior, medio, menor);
			}

			entrada.close();
		}
	}
}

// Escreva um algoritmo que leia três valores
//inteiros e diferentes e mostre-os em ordem decrescente.
