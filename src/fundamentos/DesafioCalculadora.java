package fundamentos;

import java.util.Scanner;


public class DesafioCalculadora {

	public static void main(String[] args) {
//Ler num1
		//Ler num 2
		// + - * / %
		/*Scanner num1 = new Scanner(System.in);
		Scanner num2 = new Scanner(System.in);
		JOptionPane
		Scanner resulted = num1+num2+entrada.next ;
	*/
		Scanner entrada = new Scanner(System.in);
		
		System.out.println("Informe o número:");
		double num1 = entrada.nextDouble();
		
		System.out.println("Informe o segundo número:");
		double num2 = entrada.nextDouble();
		
		System.out.println("Informe a operação:");
		String op = entrada.next();
		//Lógica next pega o valor e joga em op operaçõ
		double resultado = "+".equals(op)? num1 + num2 : 0;
		resultado = "-".equals(op) ? num1 - num2 : resultado;
		resultado = "*".equals(op) ? num1 * num2 : resultado;
		resultado = "/".equals(op) ? num1 / num2 : resultado;
		resultado = "%".equals(op) ? num1 % num2 : resultado;
		System.out.printf("%.2f %s %.2f=%.2f",
				num1,op,num2, resultado);
		
		entrada.close();
		
	}

}
