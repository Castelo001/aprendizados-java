package fundamentos;

import java.util.Scanner;
//trim-> tira os espaços em branco 
// para comparar duas Strings usar o equals
//Next tira os espaços em branco
//NextLine não tira os espaços em branco
public class TIpoStringEquals {

	public static void main(String[] args) {
		System.out.println("2" == "2");
//COMPARE STRINS USANDO O EQUALS <--
		String s1 = new String("2");
		System.out.println("2" == s1);
		System.out.println("2".equals(s1));

		Scanner entrada = new Scanner(System.in);
//nextLine não tira os espaços em branco
		String s2 = entrada.next();
		System.out.println("2" == s2.trim());
		System.out.println("2".equals(s2.trim()));
		//trim tira os espaços em branco
		//equals vai comparar os conteudos sem entrar em nada da Strings
		entrada.close();

	}

}
