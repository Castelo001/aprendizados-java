package atividadeControle;

import java.util.Scanner;

public class Atividade3 {

	public static void main(String[] args) {
		// . Criar um programa que receba duas notas parciais,
		// calcular a média final. Se a nota do aluno for maior ou igual a 7.0
		// imprime no console "Aprovado", se a nota for menor que 7.0 e maior
		// do que 4.0 imprime no console "Recuperação", caso contrário
		// imprime no console "Reprovado".
		Scanner entrada = new Scanner(System.in);
		System.out.println("Informe a 1ª nota");
		double nota1 = entrada.nextDouble();

		if (nota1 > 10 || nota1 < 0) {
			System.out.println("Nota inválida!! ");
		entrada.close();
		return;
		
		}
		System.out.println("Informe a 2ª nota");
		double nota2 = entrada.nextDouble();
		if (nota2 > 10 || nota2 < 0) {
			 System.out.println("Nota inválida!! ");
			 entrada.close();
				return;
		}

		double media = (nota1 + nota2) / 2;
		if (media >= 7) {
			System.out.println("Aprovado!!: " + media);
		} else if (media >= 4) {
			System.out.println("Recuperação; " + media);
		} else {
			System.out.println("Reprovado a média é : " + media);
		}

		entrada.close();
	}

}

