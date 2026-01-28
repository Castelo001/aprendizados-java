package atividadeControle;

import java.util.Scanner;

public class AtividadeControle07 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		int numero = 0;
		int soma = 0;
		while (numero >= 0){
			System.out.println("Informe um numero"
					+ " inteiro ou então negativo para sair");
			numero = entrada.nextInt();
			if (numero >= 0) {
				soma += numero;
				System.out.println("Essa é a soma até o momento: " + soma);
			}else if(numero < 0){
				System.out.println("fim do programa");
			}
		}
		entrada.close();
	}

}

/*
 * 7. Criar um programa que enquanto estiver recebendo números positivos,
 * imprime no console a soma dos números inseridos, caso receba um número
 * negativo, encerre o programa. Tente utilizar a estrutura do while. 
 * 8. Criar um programa que receba uma palavra e imprime no console 
 * letra por letra. 
 * 9 Crie um programa que recebe 10 valores e ao final imprima o 
 * maior número.
 */