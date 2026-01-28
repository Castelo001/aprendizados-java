package atividadeControle;

import java.util.Scanner;

public class AlexControle1 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.println("Digite o salário em R$");		
double salarioAtual = entrada.nextDouble();
		double reajuste = 0.0;
		double salarioFinal = 0.0;
		if(salarioAtual<3000) {
			reajuste = salarioAtual * 0.50;
		}else if  
			(salarioAtual>=3000 && salarioAtual<=10000) {
		reajuste = salarioAtual * 0.20;
	}else { 
		reajuste = salarioAtual * 0.15;
		}
salarioFinal = salarioAtual + reajuste;
System.out.println("O Salario inicial era R$: "+salarioAtual);
System.out.println("O Valor do reajuste ficou de R$: " + reajuste);
System.out.println("O Salario final ficou R$: "+ salarioFinal);





		
		entrada.close();
	}

}
/*Uma empresa decide dar um reajuste a seus funcionários de acordo 
 * com os critérios seguintes:
 50 % para aqueles que ganham menos de 3000
	20 % para aqueles que ganham entre 3000 e 10000 (inclusive)
	15 % para os demais
		Escreva um programa que
	Leia o salário de um funcionário
	Calcule o valor do reajuste
	Calcule o salário final
	Mostre o resultado
*/