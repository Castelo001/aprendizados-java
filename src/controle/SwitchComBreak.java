package controle;

import java.util.Scanner;

public class SwitchComBreak {
//Usuario vai digitar um valor e ele vai entrar em um case específico
	// cada linha de código vai ter um break

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		String conceito = "";
		System.out.println("informe a nota:");
		int nota = entrada.nextInt();

		switch (nota) {
		case 10:
		case 9:
			conceito = "A";
			break;
		case 8:
		case 7:
			conceito = "B";
			break;
		case 6:
		case 5:
			conceito = "C"; 
			break;
		case 4:
		case 3:
			conceito = "D";
			break;
		case 2:
		case 1:
			conceito = "E";
			break;
		default:
			conceito = "não informado!";
		}
		System.out.println("Conceito é " + conceito);
		entrada.close();
	}
}

//scanner.close;
// switch(nota);
