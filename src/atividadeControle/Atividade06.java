package atividadeControle;

import java.util.Random;
import java.util.Scanner;

public class Atividade06 {
//Usa do while, if , else if e o break
	public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);
	int continuar;
	int numeroSorteado;
	int tentativas;
	int numero;
	do{
		System.out.println("Sorteando um Numero entre 0 e 100");
		Random numeroAleatorio = new Random();
		numeroSorteado = numeroAleatorio.nextInt(101);
		
		System.out.println("O jogo começou, será que consegue vencer?");
		tentativas = 0;
		do {
			tentativas++;
			System.out.printf("tentativas %d: ",tentativas);
			numero = entrada.nextInt();
		if(numero < numeroSorteado) {
			System.out.println("O numero: " + numero
					+ " é menor que o numero sorteado");
		}else if (numero > numeroSorteado) {
				System.out.println("O numero: "+numero
						+ " é maior que o numero sorteado");
		}else {
			System.out.println("Parebéns você acertou, o numero é : "
		+numero +" Em "+tentativas+" tentativas");
		break;
		}
		}while(tentativas !=10);
		
		System.out.println("Digite 0 para sair,"
				+ " ou qualquer outro numero para continuar");
		
		continuar = entrada.nextInt();
	}while(continuar !=0);
		
		entrada.close();
	}}
/*
 * 6. Jogo da adivinhação: Tentar adivinhar um número entre 0 - 100. Armazene um
 * numero aleatório em uma variável. O Jogador tem 10 tentativas para adivinhar
 * o número gerado. Ao final de cada tentativa, imprima a quantidade de
 * tentativas restantes, e imprima se o número inserido é maior ou menor do que
 * o número armazenado.
 */
