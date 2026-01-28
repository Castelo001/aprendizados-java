package controle;

import java.util.Scanner;

public class DesafioWhileTent {

	public static void main(String[] args) {
Scanner entrada = new Scanner(System.in);
int quantidadeNotas = 0;
double nota = 0;
double total = 0;
while(nota != -1) {
	System.out.println("informe uma nota ou -1 pra sair");
	nota = entrada.nextDouble();
	if ( nota >=0 && nota <=10) {
		quantidadeNotas++;
		total +=nota ;
	}else if (nota !=-1){
		System.out.print("nota inválida");
	}
}
double media = total / quantidadeNotas;
System.out.println(media);
entrada.close();
	}

}
