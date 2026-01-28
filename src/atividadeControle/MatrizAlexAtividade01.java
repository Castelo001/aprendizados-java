package atividadeControle;

import java.util.Scanner;

public class MatrizAlexAtividade01 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
        int[][] assentos = new int[4][20];
        int opcao;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Reservar assento");
            System.out.println("2. Exibir assentos");
            System.out.println("3. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    reservarAssento(assentos, scanner);
                    break;
                case 2:
                    exibirAssentos(assentos);
                    break;
                case 3:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 3);

        scanner.close();
    }

    private static void reservarAssento(int[][] assentos, Scanner scanner) {
        System.out.print("Digite o setor (1-4): ");
        int setor = scanner.nextInt() - 1;
        System.out.print("Digite o número do assento (1-20): ");
        int lugar = scanner.nextInt() - 1;

        if (setor < 0 || setor >= 4 || lugar < 0 || lugar >= 20) {
            System.out.println("Setor ou lugar inválido!");
        } else if (assentos[setor][lugar] == 1) {
            System.out.println("Assento já reservado!");
        } else {
            assentos[setor][lugar] = 1;
            System.out.println("Assento reservado com sucesso!");
        }
    }

    private static void exibirAssentos(int[][] assentos) {
        System.out.println("\nAssentos:");
        for (int i = 0; i < assentos.length; i++) {
            System.out.print("Setor " + (i + 1) + ": ");
            for (int j = 0; j < assentos[i].length; j++) {
                if (assentos[i][j] == 1) {
                    System.out.print("R ");
                } else {
                    System.out.print("L ");
                }
            }
            System.out.println();
        }
		/*Para implementar um programa que gere os ingressos das
		 *  apresentações de um teatro com 4 setores e 20 lugares cada,
		 *   podemos usar uma matriz bidimensional para representar os 
		 *   assentos. Vamos considerar que o teatro permite reservar e 
		 *   exibir o status dos assentos.
		 */
		
		
	}

}
