package arrays;

import java.util.Scanner;

public class AtvForEatchTent2 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.print("Digite quantas notas:");
		int qtdNotas = entrada.nextInt();
		double[] notas = new double[qtdNotas];
		for (int i = 0; i < notas.length; i++) {
			System.out.print("Informe a nota" + (i + 1) + ": ");
			notas[i] = entrada.nextDouble();
		}
		double total = 0;
		for (double nota : notas) {
			total += nota;
		}
		System.out.println("A media das notas é: " + total / notas.length);

		entrada.close();
	}

}
