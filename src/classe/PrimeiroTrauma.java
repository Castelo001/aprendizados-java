package classe;

public class PrimeiroTrauma {

	int a = 3;
	static int b = 4; 
	public static void main(String[] args) {
		// AQUI FOI CRIADO O DESAFIO DE AJEITAR O CODIGO
		// INT a ESTAVA FORA DO METODO, CRIUOU A INSTÂNCIA 
		// P E ACESSOU a
		
		
		PrimeiroTrauma p = new PrimeiroTrauma();
		System.out.println(p.a);// aqui criou a instancia e acessou 
		// o atributo a a partir da nova instancia.
		
		System.out.println(b); //colocou o valor b static e pode
		// acessar o b dIreto
	}

}
