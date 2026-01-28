package controle;

import java.util.Scanner;

public class DesafioMoeda {

	public static void main(String[] args) {
		try (Scanner entrada = new Scanner(System.in)) {
			System.out.println("Digite quantos reais quer converter:");
			double valorEmReais = entrada.nextDouble();

			if (valorEmReais < 0) {
				System.out.println("Escolha um valor positivo");
				return;
			}

			final double TAXA_DOLAR = 5.29;
			final double TAXA_IENE = 0.033;
			final double TAXA_LIBRA_ESTERLINA = 7.16;
//Essas variaveis criadas dentro do else facilita manutenção, 
			double valor1 = valorEmReais / TAXA_DOLAR;
			double valor2 = valorEmReais / TAXA_LIBRA_ESTERLINA;
			double valor3 = valorEmReais / TAXA_IENE;

			System.out.println(
					"Digite uma opção:\n 1.Para converter para Dolar \n 2.Para converter para Libra \n 3.Para converter para Iene");
			int opcao = entrada.nextInt();
			if (opcao == 1) {
				System.out.printf("O valor em Dolar é: %.2f", valor1);
			} else if (opcao == 2) {
				System.out.printf("O valor em Libra Esterlina é: %.2f", valor2);
			} else if (opcao == 3)

			{
				System.out.printf("O valor em Iene é: %.2f", valor3);
			} else
				System.out.println("Escolha uma opção correta");

			{

			}
		}
	}
}
