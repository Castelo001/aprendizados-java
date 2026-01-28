package atividadeControle;

import java.util.Scanner;

public class AlexCCondicionalAtv04 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.println("Digite a altura: ");	
double altura = entrada.nextDouble();
System.out.println("Digite a o sexo: ");
char sexo = entrada.next().charAt(0);
double pesoIdeal=0;
	if(sexo =='M'||sexo=='m') {
		pesoIdeal = (72.7 * altura)-58;
	}else if (sexo=='F' || sexo == 'f'){
		pesoIdeal = (62.1 * altura)-44.7;
	}else {
		System.out.println("Sexo inválido. Digite M ou F para");
		entrada.close();
return;
	}

System.out.printf("O peso ideal é : %.2f kg\n", pesoIdeal);
entrada.close();
	}

}
/*Faça um programa que receba a altura e o sexo de uma pessoa e 
 * calcule e mostre o peso ideal, utilizando as seguintes fórmulas
 *  (onde h corresponde à altura):
Homens: (72.7 * h) - 58
Mulheres: (62,1 * h) - 44,7
 */
