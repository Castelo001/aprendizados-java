package fundamentos;

public class TipoString {

	public static void main(String[] args) {
		System.out.println("Olá pessoal".charAt(2));// pega valores especifícos dentro da String
//At2 nesse caso o á
		String s = "Boa Tarde";
		s = s.toUpperCase();
		s = "Bom dia"; // aqui troquei a String Boa Tarde por Bom Dia
		System.out.println(s.concat("!!!"));
		System.out.println(s + "!!!");
		System.out.println(s.startsWith("Bom"));
		System.out.println(s.toLowerCase().startsWith("bom"));
		// Lower considerando somente as minusculas e Starwish, verifica começo
		System.out.println(s.toUpperCase().endsWith("DIA"));
		// Uper considerou todas maiusculas e verifica no end WIth/
		System.out.println(s.length());// tamanho da String
		System.out.println(s.equalsIgnoreCase("bom dia"));
		// considera todas minusculas
		var nome = "Pedro";
		var sobrenome = "Santos";
		var idade = 33;
		var salario = 12345.987;
		String maisUmaFase = ("Nome:" + nome + "\nSobrenome:" + sobrenome + "\nIdade:" + idade + "\nSalario:"
				+ salario);
		System.out.println(maisUmaFase);

		
		//System.out.pritf("O senhor %s %s tem %d anos e ganha R$%.2f.", nome, sobrenome, idade, salario);
		// print com formataçao mas não ta pegando
		String frase = String.format("\nO senhor %s %s tem %d anos e ganha R$%" + ".2f.", nome, sobrenome, idade,
				salario);
System.out.println(frase);

System.out.println("Frase qualquer".contains("qual"));
System.out.println("Frase qualquer".indexOf("qual"));
System.out.println("Frase qualquer".substring(6));
System.out.println("Frase qualquer".substring(6, 10));
System.out.println("Frase qualquer".replaceFirst(nome, frase));
	
	}

}
