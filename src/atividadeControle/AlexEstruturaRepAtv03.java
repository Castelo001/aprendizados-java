package atividadeControle;

import java.util.Scanner;

public class AlexEstruturaRepAtv03 {

	public static void main(String[] args) {
		 Scanner entrada = new Scanner(System.in);
	        int somaIdades = 0;

	        // Laço para ler a idade de 05 pessoas
	        for (int i = 1; i <= 05; i++) {
	            System.out.print("Digite a idade da pessoa " + i + ": ");
	            int idade = entrada.nextInt();
	            somaIdades += idade; // Adiciona a idade à soma
	        }

	        // Exibe a soma das idades
	        System.out.println("A soma das idades é: " + somaIdades);

	        entrada.close();
	}

}
