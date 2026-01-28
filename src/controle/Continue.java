package controle;

public class Continue {
// è usado para pular um código em determinada iteração
	// VÊ ai usando a formula para imprimir numeros pares
	//
	public static void main(String[] args) {
		for (int i = 0; i < 10; i++) {
			if (i % 2 == 1) {
				// está ignorando numeros impares
				continue;
			}
			System.out.println(i);
		}
		for (int i = 0; i < 10; i++) {
			if (i == 5)
				continue;
			System.out.println(i);
//Aqui está ignorando o numero 5
		}
	}
}
