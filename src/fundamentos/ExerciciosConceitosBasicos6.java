package fundamentos;

//import java.util.Scanner;

public class ExerciciosConceitosBasicos6 {
	public static void main(String[] args) {
		/*
		 * Criar um programa que resolve equações do segundo grau (ax2 + bx + c = 0)
		 * utilizando a fórmula de Bhaskara. Use como exemplo a = 1, b = 12 e c = -13.
		 * Encontre o delta 1 + 2x + 12x -13 = x 14x-12 ax²+bx+c=0 
		 * -b±√(b²-4ac))/(2a).
		 */

		// a = 1, b = 12 e c = -13.
		//Scanner entrada = new Scanner(System.in);
		System.out.println("Equação:ax2 + bx + c = 0");

		int a = 1;

		int b = 12;

		int c = -13;

		System.out.println("O valor de a é =" + a);
		System.out.println("O valor de b é =" + b);
		System.out.println("O valor de c é =" + c);
		int delta1 = ((b * b) - (4 * a * c));
		double finalDelta = -b + Math.sqrt(delta1)/(2*a);
		// Math.sqrt calcula a raiz quadrada de um numero
		System.out.println("O valor de delta é: " + finalDelta);
		
	}

}
