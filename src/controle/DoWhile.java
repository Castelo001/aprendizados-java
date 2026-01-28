 package controle;

import java.util.Scanner;
// trexos de códiso no template que podem ser usados na ide
public class DoWhile {

	public static void main(String[] args) {

		Scanner entrada = new Scanner(System.in);
		 String texto = "por favor";
		
		do {
			System.out.println("Você precisa falar"+"as palavras mágicas...");
			 System.out.println("Quer sair?");
			 texto = entrada.nextLine();
		 } while(!texto.equalsIgnoreCase("por favor"));
		 // AQUI O ! ELE REPETE ENQUANTO NAO ESCREVER POR FAVOR
		 System.out.println("Obrigado");
		
		entrada.close();
		//if(...) setenca;ou{}
		//while(...) sentenca; ou {}
		//for(...; ...; ...) sentenca; ou {}
		
		// Estruturas mais usadas for |while | do while
		
		//do SENTENÇA; OU {} while(...); 
		// UNICA SETENCA SE CODIGO QUE USA ;
		//pelo menos uma vez ela será escrita
	}
}
