package controle;

import java.util.Scanner;

public class CaixaEletronico {

	public static void main(String[] args) {
		try (Scanner entrada = new Scanner(System.in)) {

			double saldo = 200.00;
            double saque = 0;

			while(saque <= saldo && saque >0 ) {			
				
				System.out.println("Digite o valor do saque:");
				saque = entrada.nextDouble();
			}
			 
	      saldo -= saque;
	      System.out.println("Seu saldo é:"+saldo);
			if(saldo ==0) {System.out.println("Sua conta ficou zerada!");}
			
			
			
		}}}
			
			
			
			
			
			
			
			
			
			
			
			/*if (saque < 0) {
				System.out.println("Digite um valor válido acima de zero!");
				return;
			}

			if (saque > saldo) {
				System.out.println("Saldo insuficiente para saque. "
			+ "\nSeu saldo atual é:" + saldo);
				return;
			}saldo -= saque;
				{System.out.println("Saque realizado com sucesso");
				System.out.println("Seu saldo é:"+saldo);
				
				if(saldo==0) {System.out.println("Aviso:Sua conta está zerada.");
			}
				/*Economia de lógica: Se você já validou os erros no topo,
				 *  o final do código fica livre para a "vitoria".
                  Operadores de Atribuição: Usei saldo -= saque.
                  É uma forma profissional de escrever saldo = saldo - saque.
}
	}
}}
			 */