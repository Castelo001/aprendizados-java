package fundamentos;

import java.util.Scanner;
public class DesafioConversao0126 {
	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.println("Digite o primero sálario");
String salario1 = entrada.nextLine().replace(",", ".");
	double valor1 = Double.parseDouble(salario1);
	System.out.println("Digite o segundo salário");
	String salario2 = entrada.nextLine().replace(",", ".");
	double valor2 = Double.parseDouble(salario2);
	System.out.println("Digite o terceiro salário");
	String salario3 = entrada.nextLine().replace(",", ".");
	double valor3 = Double.parseDouble(salario3);
	double media = (valor1 + valor2 + valor3)/3;
	System.out.printf("A media de salário é: %f:", media);
	entrada.close();
	}}