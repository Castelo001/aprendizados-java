package fundamentos;

public class OperadoresAritimeticos {

	public static void main(String[] args) {
		/*
		 * Unário Postfix a++ só um operador -->> Préfixada ++a Binário 3 + 4 infix
		 * Ternário caso especial onde tem V ? V : V tem 3 operandos. OPERADORES: -
		 * Aritimeticos -Relacionais - Logicos - Atribuição 3+4 -5/6
		 */
		System.out.println(2 + 3);
		var x = 34.56;
		double y = 2.2;

		System.out.println(x + y);
		System.out.println(x - y);
		System.out.println(x * y);
		System.out.println(x / y);

		int a = 8;
		int b = 3;

		System.out.println(a + b);
		System.out.println(a - b);
		System.out.println(a * b);
		System.out.println(a / b);
		System.out.println(a / (double) b);
		System.out.println(a / (float) b);

		System.out.println(a % b);
		System.out.println(8 % 3);
		
		System.out.println(x+y-a*b);

	}

}
