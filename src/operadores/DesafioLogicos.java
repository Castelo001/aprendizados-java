package operadores;

public class DesafioLogicos {

	public static void main(String[] args) {
		// Trabalho na terça (V ou F)
		// Trabalho na quinta (V ou F)
		// Se os dois trabalhos derem certo vai no fnds comprar uma TV 50Polegadas
		// se só um der certo vai comprar a de 32 Plgds
		// nos dois trabalhos vai tomar sorvete
		// se nenhum dos trabalhos der certo a família vai ficar em casa.
		// sorvete : criar vriável

		boolean trabalho1 = true;
		boolean trabalho2 = true;
		boolean ComprouTv50 = trabalho1 && trabalho2;

		boolean ComprouTv32 = trabalho1 ^ trabalho2;
		boolean TomouSorvete = trabalho1||trabalho2;
		boolean FicouMaisSaudavel = !TomouSorvete;
		System.out.println("Comprou Sorvete?." + TomouSorvete);
		System.out.println("Mais Saudável?." + FicouMaisSaudavel);
		System.out.println("Comprou TV 50'' ?" + ComprouTv50);
		System.out.println("Comprou TV 32'' ?" + ComprouTv32);

		/*
		 * System.out.println("Trabalhou dois dias: Comprou TV50 e tomou sorvete.");
		 * System.out.println(trabalho1 && trabalho2); System.out.println(ComprouTv50 ||
		 * ComprouTv32); System.out.println(TomouSorvete);
		 * 
		 * System.out.println("Trabalhou somente um dia: Comprou TV32 e tomou sorvete."
		 * ); System.out.println(trabalho1 && !trabalho2);
		 * System.out.println(!ComprouTv50 || !ComprouTv32);
		 * System.out.println(TomouSorvete);
		 * 
		 * 
		 * System.out.
		 * println("Não trabalhou nenhum dia:Não Comrpou TV e não tomou sorvete.");
		 * System.out.println(!trabalho1 && !trabalho2); System.out.println(!ComprouTv50
		 * || ComprouTv32); System.out.println(!TomouSorvete);
		 */

	}

}
