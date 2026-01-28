package atividadeControle;

import java.util.Scanner;

public class AlexCCondicionalAtv05 {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
	System.out.println("Digite o numero de lados do polígono");
	int nmrDeLados = entrada.nextInt();
	System.out.println("Digite a medida do lado em cm: ");
	double medidaLado = entrada.nextDouble();
	double area = 0;
	 if(nmrDeLados == 3) {
		System.out.println("TRIÂNGULO");
		 // Área do Trigangulo equilatero = raiz3 / 4 * lado²[ = abaixo!!->}
		 area = (Math.sqrt(3)/4)* Math.pow(medidaLado, 2);
	 System.out.printf("Área : %.2f cm² \n",area);
	 }else if (nmrDeLados == 4) {
		 System.out.println("QUADRADO");
		 area = Math.pow(medidaLado, 2);
		 System.out.printf("Área : %.2f cm²\n",area);
	 }else if (nmrDeLados == 5) {
System.out.println("PENTAGONO");
	 }else{
		 System.out.println("Poligono não suportado pelo programa");
	 }
	entrada.close();
	}

}
/*Escreva um programa para ler o número de lados de um 
 * polígono regular e a medida do lado (em cm).
 *  Calcular e imprimir o seguinte:
Se o número de lados for igual a 3 escrever: TRI NGULO e o valor da área.
Se o número de lados for igual a 4 escrever: QUADRADO e o valor da área.
Se o número de lados for igual a 5 escrever: PENTÁGONO
*/