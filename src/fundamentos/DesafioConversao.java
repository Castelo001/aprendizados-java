package fundamentos;

import javax.swing.JOptionPane;

public class DesafioConversao {

	public static void main(String[] args) {
		/*
		 * A partir do scanner pegar 3 Strings usando NextLine ou Next= Unica Palavra
		 * NextLine= Linha inteira de texto e no final converte o texto em valor numério
		 * e tira a média recebe 3 salários de um funcionário e calcular a média , ele
		 * poderá receber virgula ou ponto
		 */
		String salario1 = JOptionPane.showInputDialog("Digite o primeiro salário").replace(",",".");
		System.out.println(salario1);
		
		String salario2 = JOptionPane.showInputDialog("Digite o primeiro salário").replace(",",".");
		System.out.println(salario2);
		
		String salario3 = JOptionPane.showInputDialog("Digite o primeiro salário").replace(",",".");
		System.out.println(salario3);

		double Div1 = Double.parseDouble(salario1);
		double Div2 = Double.parseDouble(salario2);
		double Div3 = Double.parseDouble(salario3);
		double SalarioFinal = (Div1 + Div2 + Div3) / 3;
		JOptionPane.showMessageDialog(null, SalarioFinal);
		System.out.println(SalarioFinal);
		// at java.base/jdk.internal.math.FloatingDecimal.readJavaFormatString
		// Se o seu Locale estiver configurado como "pt-BR",
		// você pode contornar esse problema durante o curso
		// utilizando a "," como separador decimal em vez de "." nos inputs,
		// ou então pode alterar o Locale diretamente no programa.
		// Para isso, basta importar a biblioteca java.util.Locale e
		// adicionar o comando
		// Locale.setDefault(new Locale("en", "US")); dentro da função main do seu
		// programa.
		// Para verificar qual que é a seu locale por padrão use
		// System.out.println(Locale.getDefault());.

	//}

	//private static String replace(String string, String string2) {
		// TODO Auto-generated method stub
		//return null;
	}

}
