package atividadeControle;

import java.util.Scanner;

public class Atividade08 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite uma palavra");
		String palavra = entrada.nextLine();
		//Converte a string palavra em um array de caracteres ||(char[])
		// Cada caractere da string será um elemento do array.||chamado letras.
		char[]  letras= palavra.toCharArray();
		//inicializa um array de char chamado letras[]
		// e usa a string nicializada antes e converte para char
		for(int i = 0; i < letras.length; i++) {
			System.out.println(letras[i]);
		}
		
		
		
		
		entrada.close();
	} 
}
/* 8. Criar um programa que receba uma palavra e imprime
 *  no console letra por letra. 
 * Este programa solicita ao usuário que digite uma palavra, 
 * converte essa palavra em um array de caracteres, e então 
 * imprime cada caractere em uma nova linha. O uso de toCharArray()
 *  permite manipular diretamente cada caractere da string, 
 * e o laço for percorre todos os caracteres para impressão.
 * 9 Crie um programa que recebe 10 valores e ao final imprima o maior número.
 */
