package atividadeControle;

import java.util.Scanner;

public class AlexEstruturaRepAtv01 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.println("Digite seu nome");
String nome = entrada.nextLine();
System.out.println("Digite um numero");
int numero = entrada.nextInt();
for(int i = 1; i<=numero; i++) {
	System.out.println(nome);
	
}

	
	
	
	
	
entrada.close();	
	}

}
/*Aqui está um exemplo de código Java que lê o nome e um número 𝑁
N do usuário e, em seguida, escreve o nome dele na tela N vezes:
*/