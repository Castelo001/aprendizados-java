package arrays;

//import java.util.Arrays;
import java.util.Scanner;

public class ExercicioDoisForeach {

	public static void main(String[] args) {
//Calcular a media dos aluno; Usuario vai dizer quantiade de notas
		// e a quantidade de alunos, Quebrar em dois laços for
		// for tradicional, digite a nota 1 array1
		// Salve os dados no array informando o indice
		// somar todas as notas e exibira media dos aluno
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Quantas notas:");
		//double nota = entrada.nextDouble();
		int qtdeNotas = entrada.nextInt();
		
		double[] notas = new double[qtdeNotas];
		
		for(int i = 0; i < notas.length; i++) {
		System.out.print("Informe a nota " + (i+1) + ": ");
		notas[i] = entrada.nextDouble();
		}//System.out.println(Arrays.toString(notas));
		double total = 0;
		for(double nota: notas) {
			total+=nota;
		}
		double media = total / notas.length;
		System.out.println("A média é:"+media + "!");
		
		
		
		entrada.close();
	}

}
