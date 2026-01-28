package fundamentos;

import java.util.Scanner;

public class DesafioCalculadora2 {

	public static void main(String[] args) {

		Scanner entrada= new Scanner(System.in);
		 
		System.out.println("Digite o primeiro numero:");
		String numero1s = entrada.nextLine();
		
		System.out.println("Digite o segundo numero:");
		String numero2s = entrada.nextLine();
		
		System.out.println("Digite a operação:");
		String operador = entrada.next();
		
		double calculoNm1 = Double.parseDouble(numero1s);
		double calculoNm2 = Double.parseDouble(numero2s);
				
		double resultado = operador.equals("+") ? calculoNm1 + calculoNm2 : 0;
		resultado = operador.equals("-") ? calculoNm1 - calculoNm2 :resultado;
		resultado = operador.equals("*") ? calculoNm1 * calculoNm2 :resultado;
		resultado = operador.equals("/") ? calculoNm1 / calculoNm2 :resultado;
		resultado = operador.equals("%") ? calculoNm1 % calculoNm2 :resultado;
		
		System.out.printf("%.2f %s %.2f = %.2f",
				calculoNm1, operador ,calculoNm2, resultado);
		
		
		
		
		
		
		
		entrada.close();
		
		
		
		
		
	}

}
