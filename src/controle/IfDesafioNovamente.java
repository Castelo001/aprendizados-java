package controle;

import java.util.Scanner;

public class IfDesafioNovamente {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite a Nota do Aluno:");

		Double Nota = entrada.nextDouble();

		if (Nota > 10 || Nota < 0) {
			System.out.println("Nota inválida,Digite uma nota valida!");
		} else if (Nota >= 9) {
			System.out.println("Conceito A");
		} else if (Nota >= 8) {
			System.out.println("Conceito B");
		} else if (Nota >= 7) {
			System.out.println("Conceito C");
		} else if (Nota >= 6) {
			System.out.println("Conceito D");
		} else if (Nota >= 5) {
			System.out.println("Conceito E");
		} else {
			System.out.println("Conceito F");
		}
		/*
		 * CUIDADO! Uso de vários booleanos faz com que em algums programas o código
		 * quebre e seja difícil ver o erro. Mais Profissional: if (Nota > 10 || Nota
		 * <0) { System.out.println("Nota inválida"); } else if (Nota >= 9) {
		 * System.out.println("Conceito A");
		 * 
		 * Double Nota = entrada.nextDouble(); boolean ConceitoA = Nota == 10 || Nota >=
		 * 9; boolean ConceitoB = Nota == 8.9 || Nota >= 7;//Se For maior que 7,
		 * Conceito A e B boolean ConceitoC = Nota == 6.9 || Nota >= 5; boolean
		 * ConceitoD = Nota == 4.9 || Nota >= 3; boolean ConceitoE = Nota == 2.9 || Nota
		 * >= 0;
		 * 
		 * if (Nota > 10 || Nota < 0) { System.out.println("Digite uma Nota Válida!"); }
		 * else if (ConceitoA) { System.out.println("ConceitoA"); } else if (ConceitoB)
		 * { System.out.println("ConceitoB"); } else if (ConceitoC) {
		 * System.out.println("ConceitoC"); } else if (ConceitoD) {
		 * System.out.println("ConceitoD"); } else if (ConceitoE) {
		 * System.out.println("ConceitoE");
		 * 
		 * }
		 */

		entrada.close();
	}

}
