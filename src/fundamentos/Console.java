package fundamentos;

import java.util.Scanner;

public class Console {

	public static void main(String[] args) {
		System.out.print("Bom");
		System.out.print(" dia!\n\n");

		System.out.println("Bom");
		System.out.println("dia");

		System.out.printf("Megasena: %d %d %d %d %d %d %n", 1, 2, 3, 4, 5, 13);
//printf formatação recebe vários comandos para facilitar a execução
//%cada %d recebe um numero int em determinada prosição.
		System.out.printf("Salário:%.1f%n", 1234.5678);
		System.out.printf("Nome:%s%n", "João");
		Scanner entrada = new Scanner(System.in);
// vai monitorar toda entrada do teclado (System.in) ou periférico
		System.out.print("Digite o seu nome:");
		String nome = entrada.nextLine();
		System.out.print("Digite o seu sobrenome:");
		String sobrenome = entrada.nextLine();
		System.out.print("Digite a sua idade: ");
		int idade = entrada.nextInt();
		System.out.printf("%s %s tem %d anos.%n", nome, sobrenome, idade);
		entrada.close();
		/*
		 * Scanner teclado = new Scanner(System.in);
		 * 
		 * System.out.println("Qual a sua idade?"); int idade = teclado.nextInt();
		 * System.out.println("Qual o seu nome?"); String nome = teclado.nextLine();
		 * System.out.println("Qual o seu sobrenome?"); String sobrenome =
		 * teclado.nextLine();
		 * 
		 * teclado.close(); Qual a sua idade? 25 Qual o seu nome? Qual o seu sobrenome?
		 * Silva Esse método faz a leitura de um único número, por exemplo, 58 ou 958.
		 * Mas quando digitamos os inputs, além do valor que deve ser lido, também
		 * apertamos enter, o que gera um caracter "\n" no buffer de entrada (fila de
		 * coisas que devem ser lidas), que é uma representação do enter. FORMA CORRETA
		 * =>Scanner teclado = new Scanner(System.in);
		 * 
		 * System.out.println("Qual a sua idade?"); int idade = teclado.nextInt();
		 *-->> teclado.nextLine(); //lê o "\\\\n" que o teclado.nextInt() deixa para trás.
		 * System.out.println("Qual o seu nome?"); String nome = teclado.nextLine();
		 * System.out.println("Qual o seu sobrenome?"); String sobrenome =
		 * teclado.nextLine();
		 * 
		 * teclado.close();
		 */

	}

}
