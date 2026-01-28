package fundamentos;

public class WrappersEmpacotador {

	public static void main(String[] args) {
//byte
		Byte b = 100;
		Short s = 1000;

		// Integer.parseInt("1000");
		// (entrada.next()); converti String p valor inteiro
		Integer i = 10000;// int Integer é a classe do inteiro
		Long l = 100000L; // long tipo primiritov Long -> Classe
		
		System.out.println(b.byteValue()); 
		System.out.println(s.toString());
		System.out.println(i * 3);
		System.out.println(l / 3);
		
		Float f = 123.10F;
		System.out.println(f);

		Double d = 1234.5678;
		System.out.println(d);

		Boolean bo = Boolean.parseBoolean("true");
		System.out.println(bo);
		System.out.println(bo.toString().toUpperCase());// converti o boolean
		// para string e ai ele consegue receber funções.

		Character c = '#';// char --> tipo primitivo
		System.out.println(c + "...");
	}

}
