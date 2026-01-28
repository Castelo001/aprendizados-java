package fundamentos;

public class DesafioOperadoresLogicos {

	public static void main(String[] args) {
		boolean trabalhoTerca  = true;
		boolean trabalhoQuinta = false;

		boolean comprouTv50 = trabalhoQuinta && trabalhoTerca;
		boolean comprouTv32 = trabalhoQuinta ^ trabalhoTerca;

		boolean tomarSorvete = trabalhoQuinta || trabalhoTerca;
		boolean ficarEmcasa = !trabalhoQuinta && !trabalhoTerca;

		System.out.println("Comprou Tv de 50'" + " " + comprouTv50);
		System.out.println("Comprou Tv de 32'" + " " + comprouTv32);
		System.out.println("Tomou Sorvete" + " " + tomarSorvete);
		System.out.println("Ficou em casa, mais saudável!'" + " " + ficarEmcasa);

	}

}
