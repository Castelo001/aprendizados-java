package controle;

import javax.swing.JOptionPane;

public class IfElse {

	public static void main(String[] args) {
		String valor = JOptionPane.showInputDialog("Informe o número");
		int numero = Integer.parseInt(valor);
        //fazendo o modulo do numero por 2 pra saber se é par ou impar

		if (numero % 2 == 0)
			System.out.println("Número par!");
		if (numero % 2 == 1)
			System.out.println("Número impar!");

		// pode ser um bloco ou sequencia de código

		if (numero % 2 == 0) {
			System.out.println("Número par!");
		} else {
			System.out.println("Número ímpar!");
		}
	}

}
