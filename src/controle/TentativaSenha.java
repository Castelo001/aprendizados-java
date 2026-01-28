package controle;

import java.util.Scanner;

public class TentativaSenha {

	public static void main(String[] args) {
 try (Scanner entrada = new Scanner(System.in)){
 
 String SenhaCorreta = "";
 
 while(!SenhaCorreta.equals("java123")) {
	System.out.println("Digite a senha:");
	 SenhaCorreta = entrada.next();
	  if (SenhaCorreta.equals("java123")) {System.out.println("Acesso permitido");
	  break;
	  }else{ System.out.println("Senha incorreta, tente novamente!");
		SenhaCorreta = "";
	}

}
}
 }}