package arrays;

import java.util.Arrays;

public class ForEachAtv1 {

	public static void main(String[] args) {
		double[] notasAulunoA = new double[4];
		System.out.println(Arrays.toString(notasAulunoA));

		notasAulunoA[0] = 7.9;
		notasAulunoA[1] = 8;
		notasAulunoA[2] = 6.7;
		notasAulunoA[3] = 9.7;
		// Para imprimir um Array usa essa clase a baixo, transforma pra String e
		// imprime.
		System.out.println(Arrays.toString(notasAulunoA));
		System.out.println(notasAulunoA[0]);
		System.out.println(notasAulunoA[notasAulunoA.length - 1]);// PEGOU ULTIMA NOTA DO ARRAY
		// System.out.println(notasAulunoA[4])
		// --> ERRO! pq nao tem indice 4. so ate o [3]
		// double totalAlunoA = 0;
		for (double notaA : notasAulunoA) {
			System.out.println((notaA )+ " ");
			// totalAlunoA += notasAulunoA[i];
		}
		// System.out.println(totalAlunoA / notasAulunoA.length);
		final double notaArmazenada = 5.9;
		double[] notasAlunoB = { 6.9, 8.9, notaArmazenada, 10 };
		// Como armazenar os valores inicializando diretamente com valores literais
		// double totalAlunoB = 0;
		// for (int i = 0; i < 3; i++) { aqui o comprimento do Array tinha sido
		// determinado
		// i < notasAlunoB.length aqui é a melhor forma, pega o total de notar do array.
		for (double notaB : notasAlunoB) {
			System.out.println((" " +notaB ));
		}
		// totalAlunoB += notasAlunoB[i];
		// totalAlunoB += notasAlunoB[i]; AQUI PEGA AS NOTAS E ATRIBUI AO TOTAL
		// EM CADA LOOP ATÉ ATINGIR A CONDIÇÃO
	}
	// System.out.println(totalAlunoB/ notasAlunoB.length);
	// AQUI PEGA O TOTAL DA SOMA DAS NOTAS E DIVIDE PELO TAMANHO DO ARRAY
}
