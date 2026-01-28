package controle;

import java.util.Scanner;

public class IfElseif {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);

		System.out.print("Digita a nota: ");

		double nota = entrada.nextDouble();
		// criando outra condição dentro do else ->
		// Se usar somente if o codigo confere todas as linhas e não para
		// somente em um dos conceitos, usar soment if quando 
		// há mais de uma resposta verdadeira
		if (nota > 10 || nota < 0) {
			System.out.println("Nota inválida!");
		} else if (nota >= 8.1) {
			System.out.println("Conceito A");
		} else if (nota >= 6.1) {
			System.out.println("Conceito B");
		} else if (nota >= 4.1) {
			System.out.println("Conceito C");
		} else if (nota >= 2.1) {
			System.out.println("Conceito D");
		}									
		{
			System.out.println("Fim");
			entrada.close();
		}
	}
}
