package fundamentos;

import java.util.Scanner;

public class DesafioAreaTriangulo {

	public static void main(String[] args) {
//Um programa que recebe a base e a altura e calcula a área.
		//Area = B x H /2
		Scanner entrada = new Scanner (System.in);
		
		System.out.println("Digite a base do triângulo:");
		String baseT = entrada.next();
		
		System.out.println("Digite a altura do triângulo:");
		String alturaT = entrada.next();
		
	    double BasedT = Double.parseDouble(baseT);
	    double AlturadT = Double.parseDouble(alturaT);
	    
	    double Area = (BasedT * AlturadT)/2;
	    
	    System.out.printf("A área do triângulo é %.2f:",Area);
	
	    entrada.close();
	}

}
