package atividadeControle;

import java.util.Scanner;

public class AlexCCondicionalAtv06 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.println("Digite um numero");
double nmrUsuario = entrada.nextDouble();

if(nmrUsuario >= 0) {
	double resultado = Math.sqrt(nmrUsuario);
System.out.println("E o resultado é: "+resultado);
}else {
	System.out.println("O numero é inválido"+nmrUsuario);
}



entrada.close();
	}

}
/*Leia um número fornecido pelo usuário.
 *  Se esse número for positivo, calcule a raiz quadrada do número.
 *   Se o número for negativo, mostre uma mensagem dizendo
 *    que o número é inválido.
*/