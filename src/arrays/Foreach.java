package arrays;

public class Foreach {

	public static void main(String[] args) {
double[] notas = {9.9, + 8.7 , 7.2 , 9.4 };

for (int i = 0; i< notas.length; i++){
	System.out.print(notas[i] + " "); // ACESSA O INCIDE "i" E INICIA O ARRAY
}// OS DOIS FOR SIGNIFICAM A MESMA COISA POREM DE FORMAS DIFERENTES.
System.out.println();
// AQUI MOSTRA O FOREACH ONDE LOGO A BAIXO
// O FOR NOTA CHAMA O ARRAY NOTAS E DEPOIS A GENTE INICIA ELE
for(double nota: notas) {
	System.out.print(nota+" ");//INICIA O ARRAY DIRETAMENTE.
}}}//INICIA A ARRAY DE UM POR UM. NO DEBUG É POSSIVEL VERIFICAR
// CADA ELEMENTO FARÁ UM LAÇO DE REPETIÇÃO AUTOMATICAMENTE.
	


