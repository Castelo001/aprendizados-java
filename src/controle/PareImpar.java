package controle;

import java.util.Scanner;

public class PareImpar {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		System.out.println("Digite um número para checar se é par ou impar");
		int numero = entrada.nextInt();
		if (numero < 0) {
			System.out.println("Número é negativo");
		}

		else if (numero == 0) {
			System.out.println("Número é zero (neutro");
		}

		else if (numero % 2 == 0) {
			System.out.println("número é par");
		} else {
			System.out.println("Número é impar");
		}
		entrada.close();
	}

}
