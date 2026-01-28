package fundamentos;

import java.util.Scanner;

public class TreinandoNovamente {

	public static void main(String[] args) {
String s = "Amanheceu";
System.out.println(s);
		//int idade = 30;
		//System.out.println(idade);
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite seu nome: ");
		String nome = entrada.nextLine();
		
		System.out.println("Digite seu sobrenome: ");
		String sobrenome = entrada.nextLine();
		System.out.println("Digite sua idade");
		int idade = entrada.nextInt();
		
		System.out.printf("%s %s tem %d anos.%n",nome, sobrenome, idade);
		entrada.close();
		
		
	}

}
