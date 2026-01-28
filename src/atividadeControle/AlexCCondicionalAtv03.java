package atividadeControle;

import java.util.Scanner;

public class AlexCCondicionalAtv03 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		System.out.println("Informe a quantidae de Maças compradas: ");
		int qtdMacas = entrada.nextInt();
		double precoMaças;
		if(qtdMacas < 12 ) { 
			precoMaças = qtdMacas * 0.30;
		}else {
			precoMaças = qtdMacas * 0.25;
		}
		System.out.printf("O valor total da compra é : R$: %.2f\n" , precoMaças);
		
		
		
		
		
		entrada.close();
	}

}
/*As maçãs custam R$0,30 cada se forem compradas menos do que uma 
		dúzia, e R$0,25 se forem compradas pelo menos doze. Escreva um 
		programa que leia o número de maçãs compradas, calcule e
		escreva o valor total da compra. */
