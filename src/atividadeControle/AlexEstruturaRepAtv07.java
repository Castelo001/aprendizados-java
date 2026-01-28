package atividadeControle;

import java.util.Scanner;

public class AlexEstruturaRepAtv07 {
public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);
int soma = 0;
int numero;



while(true) {
	System.out.println("Digite um numero(Negativo para sair)");
	numero = entrada.nextInt();
	if (numero<0) {
	break;
	
}
	soma += numero;
}
	System.out.println("A soma dos números digitados é:" + soma);
	
	
	
	entrada.close();
}
}
