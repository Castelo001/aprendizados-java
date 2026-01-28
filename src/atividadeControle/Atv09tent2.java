package atividadeControle;

import java.util.Scanner;

public class Atv09tent2 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
int valorMaior = 0;
int contador = 0;
	do{ System.out.println("Escreva um Valor");
		int valor = entrada.nextInt();
		if(valor > valorMaior) {
			valorMaior = valor;
		}
		contador++;
		}while(contador != 10);
	
	System.out.println("O maior valor foi" + valorMaior);
	entrada.close();
	}
}
