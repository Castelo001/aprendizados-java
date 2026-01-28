package atividadeControle;

import java.util.Scanner;

public class Tent8 {
public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);
System.out.println("Digite uma Palavra");	
	String palavra = entrada.nextLine();
	for (int i = 0; i < palavra.length(); i++) {
	 char letra = palavra.charAt(i);
	 System.out.println(letra);
		
	}
	
	
	
	
	
	
	
	entrada.close();
}
}
