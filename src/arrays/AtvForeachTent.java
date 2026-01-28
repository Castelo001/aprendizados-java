package arrays;

import java.util.Scanner;

public class AtvForeachTent {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
System.out.print("Informe quantas notas: ");
int qtDeNotas = entrada.nextInt();
//Aqui cria o array notas e diz que o tamanho dele será o valor que o usuario digitara em qtDeNotas
double[] notas = new double[qtDeNotas];
for (int i = 0; i < notas.length; i++) {
	System.out.println("Informe a nota "+(i+1)+ ": ");
	notas[i] = entrada.nextDouble();
}
double total = 0;
for(double nota: notas) {
	total += nota;
}
double media = total / qtDeNotas;
System.out.println("A média das notas é : "+media);

entrada.close();
	}

}
