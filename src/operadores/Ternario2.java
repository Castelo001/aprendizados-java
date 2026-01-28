package operadores;

import java.util.Scanner;

public class Ternario2 {
// Pode ser usada outra variável ternária para quando for verdadeiro : ouFalso
	// refletir o que está dentro dela
	public static void main(String[] args) {
		
		Scanner entrada = new Scanner(System.in);
		System.out.println("Digite uma altura:");

		double classALtura = entrada.nextDouble();
		
		String GiganteOuNao = classALtura >=2.50 ?
				"É Gigante" : "Alto";
		String AnaoOuNão = classALtura <=1.55 ?
				"É anão" : "É Baixo";
		String medicao = classALtura >= 1.70 ? 
				GiganteOuNao : AnaoOuNão;
		
		System.out.println(medicao);
		
		entrada.close();
	}

}
