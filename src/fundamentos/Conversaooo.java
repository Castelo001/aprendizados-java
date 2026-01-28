package fundamentos;

import java.util.Scanner;

public class Conversaooo {
	
	public static void main (String[] args) {
Scanner entrada = new Scanner(System.in);

// Replace pode ser feito na direto no sacnner
//String salario1 = entrada.nextLine().replace(",", ".");
System.out.println("Digite o primeiro salário:");	
String salario1 = entrada.nextLine();
String pontoVirgula1 = salario1.replace(",", ".");	

System.out.println("Digite o segundo salário:");	
String salario2 = entrada.nextLine();
String pontoVirgula2 = salario2.replace(",", ".");	


System.out.println("Digite o terceiro salário:");	
String salario3 = entrada.nextLine();
String pontoVirgula3 = salario3.replace(",", ".");	

Double conversao1 = Double.parseDouble(pontoVirgula1);
Double conversao3 = Double.parseDouble(pontoVirgula3);
Double conversao2 = Double.parseDouble(pontoVirgula2);
    
	Double media = (conversao1+conversao2+conversao3)/3;
	
	System.out.println(media);
	
	entrada.close();
	}
}