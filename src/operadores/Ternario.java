 package operadores;

public class Ternario {
// Ótima alternativa para quando quer pegar um número e 
	//responder se está habilitadou ou não ou cois parecida
	public static void main(String[] args) {

		double media = 5.6;
		//String resultadoParcial = media >= 7.0 ? "aprovado" : "em recuperação";
		String resultadoFinal = media >= 7.0 ? "aprovado" : "em recuperação";
		//  VALOR APROVDO QUANDO É VERDADEIRO E EM RECUPERAÇÃO QUANDO FALSO
		
		//CONDIÇÃO TERNARIA ? ->SEPARA A EXPRESSÃO DOS VALORES A SEREM ATRIBUIDOS
		System.out.println("O aluno está " + resultadoFinal);
		double horasDeEstudo = 1 ;
		String estudouBem = horasDeEstudo < 2 ? "estudou pouco" : "Estudou bem";
		System.out.println(estudouBem);
		//double nota = 9.9;
		 boolean bomComportamento = true; 
		 boolean passouPorMedia = media >=7;
		 boolean temDesconto = bomComportamento && passouPorMedia;
		 String resultado = temDesconto ? "Sim." : "Não.";
		 
		 System.out.printf("Tem desconto? %s",  resultado );
		 
		 
		
	}

}
