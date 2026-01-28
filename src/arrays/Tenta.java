package arrays;

import java.util.Scanner;

public class Tenta {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.print("informe quantas notas: ");
int qtdNota = entrada.nextInt();
 double[] notas = new double[qtdNota];
 for (int i = 0; i < notas.length; i++) {
	System.out.println("Digite a nota" +(i+1) +": ");
	notas[i]= entrada.nextDouble();
 }
 double total=0;
 for(double nota:notas) {
	 total += nota;
	 System.out.println("A soma das médias é: "+total/notas.length);
 }
 System.out.println("A soma das médias é: "+total/notas.length);









entrada.close();
	}

}
