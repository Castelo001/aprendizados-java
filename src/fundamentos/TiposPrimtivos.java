package fundamentos;

public class TiposPrimtivos {

	public static void main(String[] args) {
//tipos de funcionarios
		//tipos numéricos inteiros
		byte anosDeEmpresa = 23;
		short numerosDeVoos = 542;
		int id = 56789;
		long pontosAcumulados = 3134_845_223L;
		
		//tipos numéricos reais
		float salario = 11_445.44F;
		double vendasAcumuladas = 2_991_797_103.01;
		//Tipo booleano 
		boolean estaDeFerias = true; //true
     //Tipo caractere
		char status = 'A';	//ativo \u0010 representa unicod na tabela
	//Dias de empresa 
		System.out.println(anosDeEmpresa*365);
		// Numeros de viagens 
		System.out.println(numerosDeVoos / 2);
		//Ponto por real
       System.out.println(pontosAcumulados/vendasAcumuladas);	
       System.out.println(id+":ganha -->" + salario);
       System.out.println( "Férias?"+estaDeFerias);
       System.out.println("Status:"+ status);
       
	}

}
