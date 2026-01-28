package controle;

public class For3 {

	public static void main(String[] args) {
		//VARIAVEL I TEM ESCOPO E É DECLADRADA DENTRO DO FOR
		// ENTAO NAO ESTARA DISPONIVEL A NAO SER QUE EU TIRE O i DENTRO
		// DO LAÇO FOR E AI ELA ESTARA DISPONIVEL PARA SER USADA DEPOIS.
		for (int i = 0; i <10; ++i) {
			for (int j = 0; j < 10; ++j) {
				System.out.printf("[%d %d]", i, j);
			}
System.out.println(); 	
		}
	}

	// Mostrar questão importante: Escopo
	// Pra usar a mesma variável em outro escopo de código
	// Pode ser dita em outro escopo para ser usado
}
