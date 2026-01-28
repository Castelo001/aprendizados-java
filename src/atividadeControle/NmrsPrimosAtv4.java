package atividadeControle;

import java.util.Scanner;

public class NmrsPrimosAtv4 {

	public static void main(String[] args) {
/*4. Criar um programa que receba um número e diga se ele é um número primo.
  5. Refatorar o exercício 04, utilizando a estrutura switch.
Um número é classificado como primo se ele é maior do que um e
 é divisível apenas por um e por ele mesmo.
*/ 		int contadorDeDivisores = 0;
		Scanner scanner = new Scanner(System.in);

		System.out.println("\nDigite um numero para verificar se é primo:");
		int numero = scanner.nextInt();

		for (int i = 2; i < numero; i++) {
			if (numero % i == 0) {
				contadorDeDivisores++;
			}}
		if (contadorDeDivisores == 0) {
			System.out.println("\nO numero " + numero + " é primo.");
		} else {
			System.out.println("\nO numero " + numero + " não é primo.");
		}
		scanner.close();
			}		
			
		}
// COTADOR REPRESENTA O NUMERO DE DIVISORES ENCONTRADOS POR NUMERO
		// SE O NUMERO FORNECIDO FOR 33 ELE É DIVISIVEL POR 3 E POR 11
		// ENTÃO O CONTADOR DE VISIDORES VAI SER INCREMENTADO E FICARA = 2
