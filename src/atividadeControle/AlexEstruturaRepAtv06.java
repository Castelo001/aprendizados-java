package atividadeControle;

import java.util.Random;

public class AlexEstruturaRepAtv06 {
	public static void main(String[] args) {
		// JOga o dado até 4 vezes,
		// se for impa soma , se a soma der acima de9 o usuario ganhou

		Random random = new Random();
		int somaImpares = 0;
		int lancamentos;
		for (int i = 1; i <= 4; i++) {
			lancamentos = random.nextInt(6) + 1;
			System.out.println("Lançamento" + i + ":" + lancamentos);
			if (lancamentos % 2 != 0) {
				somaImpares += lancamentos;

			}
		}
		System.out.println("Soma dos valores ímpares: " + somaImpares);
		if (somaImpares > 9) {
			System.out.println("Parabéns! você ganhou!");

		} else {
			System.out.println("Que pena você perdeu.");
		}
	}
}