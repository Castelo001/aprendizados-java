package controle;

import java.util.Scanner;

public class Desafio {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Digite um dia da semana:");
		
		String DiaDaSemana = entrada.next();

		if ("Domingo".equalsIgnoreCase(DiaDaSemana)) {
			System.out.println("1");
		} else if ("segunda".equalsIgnoreCase(DiaDaSemana)) {
			System.out.println("2");
		} else if ("terça".equalsIgnoreCase(DiaDaSemana) || 
				  ("terca".equalsIgnoreCase(DiaDaSemana))) {
			System.out.println("3");
		} else if ("quarta".equalsIgnoreCase(DiaDaSemana)) {
			System.out.println("4");
		} else if ("Quinta".equalsIgnoreCase(DiaDaSemana)) {
			System.err.println("5");
		} else if ("Sexta".equalsIgnoreCase(DiaDaSemana)) {
			System.out.println("6");
		} else if ("Sábado".equalsIgnoreCase(DiaDaSemana)||
				"Sabado".equalsIgnoreCase(DiaDaSemana)) {
			System.out.println("7");
		} 
		entrada.close();
	}

}
