package controle;

import java.util.Scanner;

public class DesafioWhileNumero {

	public static void main(String[] args) {
 Scanner entrada = new Scanner(System.in);
 int numero = 0;
 while(numero !=10) {
	System.out.println("Digite um número de 0 a 10:");
	 numero = entrada.nextInt();}
		System.out.println("Parabéns você acertou");
		entrada.close();
		
	}

}
