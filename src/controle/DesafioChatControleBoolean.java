package controle;

import java.util.Scanner;

public class DesafioChatControleBoolean {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		System.out.println("Tem débito financeiro?");
		String financeiro = entrada.next();
		boolean temDebito = false;
		if (financeiro.equalsIgnoreCase("sim")) {
			temDebito = true;
		} else if (financeiro.equalsIgnoreCase("não")||
				(financeiro.equalsIgnoreCase("nao"))) {
			temDebito = false;
		} else {
			System.out.println("Digite uma resposta válida");
		entrada.close();
			return;
		}

		System.out.println("Qual percentual de faltas? Maior que 25 está reprovado!");
		int faltas = entrada.nextInt();
		boolean reprovadoPorFalta = faltas >25;
		// percentual = (parte / total) * 100

		System.out.println("Digite a média do aluno");
		double media = entrada.nextDouble();
		if (media > 10 || media < 0) {
			System.out.println("Digite uma média válida");
		} else if (media >= 4 && media <= 6.9 && !reprovadoPorFalta && !temDebito) {
			System.out.println("PODE fazer a PROVA FINAL!");
		} else if (media < 4 || reprovadoPorFalta) {
			System.out.println("REPROVADO!!");
		} else if (media > 6.9 && !reprovadoPorFalta && temDebito) {
			System.out.println("APROVADO! Obs:Situações financeiras pendentes");
		} else if (media > 6.9 && !reprovadoPorFalta) {
			System.out.println("APROVADO!");
			}
		entrada.close();
	}
}
