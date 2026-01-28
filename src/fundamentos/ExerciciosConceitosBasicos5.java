package fundamentos;

import java.util.Scanner;

public class ExerciciosConceitosBasicos5 {
public static void main(String[] args) {
	try (//Criar um programa que leia o valor da base e da altura
	//de um triângulo e calcule a área.
Scanner entrada = new Scanner(System.in)) {
	System.out.println("informe o valor da base do triangulo:");
	 double base = entrada.nextDouble();
	 System.out.println("informe o valor da altura do triangulo:");
	 double altura  = entrada.nextDouble();
	 double areaTri = base * altura / 2 ;
System.out.println("area do triangulo é : "+areaTri + "m²");
	
	}

}
}
