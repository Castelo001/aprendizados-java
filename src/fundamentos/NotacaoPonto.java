package fundamentos;

public class NotacaoPonto {

	public static void main(String[] args) {
		String s = "Bom dia X";
		s = s.toUpperCase();// se trocar linha 7 por 8 ele inverte a função
		s = s.replace("X", "Senhora");// nese caso a ordem importa
		s = s.concat("!!!");
		 String k = "Amanhã eu digo";
		 k = k.replace("DePoIs!!", "trofeu")
				 .intern();
		
		 System.out.println(s);
		String x = "Leo".toUpperCase();
	System.out.println(x);
	String y = "Bom dia X"
			.replace("X","Gui")
			.toUpperCase()
			.concat("!!!");
	System.out.println(y);
//Tipos Primitivos nao tem ponto o operador "."
	int a = 3;
	System.out.println(a);
	System.out.println(k);
	}

}
