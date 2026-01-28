package fundamentos;

import javax.swing.JOptionPane;

public class ConversaoStringNumero {

	public static void main(String[] args) {
		/*
		 * pra otimizar o Java dá um numero quebrado BigDecimal em java.Match para ter
		 * resultado preciso ou formatar o printf
		 */

		String valor1 = JOptionPane.showInputDialog("Digite o primeiro número");
		String valor2 = JOptionPane.showInputDialog("Digite o segundo número");

		System.out.println(valor1 + "\n" + valor2);// concatenou 2 Strings

		double numero1 = Double.parseDouble(valor1);// transforma String e Double
		double numero2 = Double.parseDouble(valor2);

		double soma = numero1 + numero2;
		System.out.println("Soma é " + soma);
		System.out.println("Média é " + soma / 2);

	}

}
