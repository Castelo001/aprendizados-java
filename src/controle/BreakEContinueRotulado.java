package controle;

public class BreakEContinueRotulado {

	public static void main(String[] args) {
//Estrutua de controle raramente usada
		// Aqui delimitamos o laço externo sendo (i) e demos um BREAK
		// no laço externo.
		//Cria ROTULO: 
		externo:for (int i = 0; i < 3; i++) {
				for (int j = 0; j < 3; j++) {
				if(i==1) {
					break externo;
				}
				System.out.printf("[%d%d]",i,j);
				}
				System.out.println();
			}
	  System.out.println("Fim!");
	}}
				
				
				
				
