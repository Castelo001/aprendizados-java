package controle;

import java.util.Scanner;

public class EstruturaEscolhaTabuada {

	public static void main(String[] args) {
		try (Scanner entrada = new Scanner(System.in)) {

			System.out.println("Digite um número de 1 a 10 para imprimir a tabuada:");

			double numeroTabuada = entrada.nextDouble();

			if (numeroTabuada > 0 && numeroTabuada <= 10) {
				for (int i = 1; i <= 10; i++) {
					double fatorMulti = (numeroTabuada * i);
					System.out.printf("%.1f x %.1f = %.1f%n", numeroTabuada, i, fatorMulti);

				}
			} else
				System.out.println("Numero Inválido.\nDigite um numero entre 1 e 10!!");

		}
	}
}
