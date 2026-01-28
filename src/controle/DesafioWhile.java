package controle;

import java.util.Scanner;

public class DesafioWhile {

	public static void main(String[] args) {
 
		//enquanto nao for digitado sair rode um bloco de codigo
		// String voce diz
		try(Scanner entrada = new Scanner(System.in)){
		
		String palavraSair = "";
		
		while(!palavraSair.equalsIgnoreCase("sair")) {
			System.out.println("Digite sair ou qualquer outra palavra"
					+ " para continuar loop:");
		palavraSair = entrada.nextLine();
		
		
		
		}}
		}
}
