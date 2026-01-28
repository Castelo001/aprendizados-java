package atividadeControle;

import java.util.Scanner;

public class AlexCCondicionalAtv07 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.println("Digite o valor do produto");	
double valorDoProduto = entrada.nextDouble();
System.out.println("Escreva a condição de pagamento");		
System.out.println("1.À vista em dinheiro ou cheque, recebe 10% de desconto");
		System.out.println("2.À vista no cartão de crédito, recebe 15% de desconto");
		System.out.println("3.Em duas vezes, preço normal de etiqueta sem juros");
		System.out.println("4.Em duas vezes, preço normal de etiqueta mais juros de 10%");
int condicaoPagamento= entrada.nextInt();
double valorFinal = valorDoProduto;
//Tive que declarar a variável valor FInal e dizer a condição dela
//antes de iniciar
switch(condicaoPagamento) {
case 1:
	valorFinal = valorDoProduto * 0.90;
	break;
case 2:
	valorFinal = valorDoProduto * 0.85;
	break;
case 3:
	
	break;
case 4:
	valorFinal = valorDoProduto * 1.10;
	break;
default:
	System.out.println("Condição de pagamento inválida");
	entrada.close();
	return;
}
System.out.printf("O valor a ser pago é: R$%.2f%n",valorFinal);


entrada.close();
	}

}
/*Elabore um algoritmo que calcule o que deve ser pago por um produto, 
 * considerando o preço normal de etiqueta e a escolha da condição de
 *  pagamento. Utilize os códigos da tabela a seguir para ler qual a
 *   condição de pagamento escolhida e efetuar o cálculo adequado.
 *    Seguem as condições:
À vista em dinheiro ou cheque, recebe 10% de desconto
À vista no cartão de crédito, recebe 15% de desconto
Em duas vezes, preço normal de etiqueta sem juros
Em duas vezes, preço normal de etiqueta mais juros de 10%
	*/
