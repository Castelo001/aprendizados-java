package atividadeControle;

import java.util.Scanner;

public class AtividadeDois {

	public static void main(String[] args) {
		/*
		 * O ano bissexto acontece a cada quatro anos e tem duração de 366 dias,
		 * diferentemente dos demais que têm 365 dias
		 * 
		 * 2. Criar um programa informa se o ano atual é um ano bissexto; ano % 4 == 0:
		 * 
		 * Verifica se o ano é divisível por 4. Se for verdade, o ano é um possível
		 * candidato a ser bissexto. ((ano % 100) != 0 || ano % 400 == 0):
		 * 
		 * Verifica duas condições: ((ano % 100) != 0 || ano % 400 == 0):
		 * ano % 100 != 0: O ano não deve ser divisível por 100, 
		 * exceto se... 
		 * ano % 400 == 0: O ano deve ser divisível por 400.
		 *
		 */
		Scanner entrada = new Scanner(System.in);
		System.out.println("Informe um Ano válido: ");
		int Ano = entrada.nextInt();
		
		boolean bissexto = Ano % 4 == 0 && ((Ano % 100) != 0 || Ano % 400 == 0 );
		
		if (bissexto == true) {
			System.out.println("O número é bissexto " + Ano);
		}else { System.out.println("O número não é bissexto");

		entrada.close();
	}

}}
