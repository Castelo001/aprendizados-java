package classe;

public class ValorVsReferencia {

	public static void main(String[] args) {
		double a = 2;
		double b = a; // atribuição por valor (Tipo primitivo)

		a++;
		b--;
		System.out.println(a + " " + b);
		Data d1 = new Data(1, 6, 2022);
		Data d2 = d1;// atribuição por referencia (Tipo Objeto)
		d1.dia = 31;
		d2.mes = 12;

		System.out.println(d1.dataFormatada());
		System.out.println(d2.dataFormatada());

		voltarDataParaValorPadrao(d2);

		System.out.println(d1.dataFormatada());
		System.out.println(d2.dataFormatada());
		int c = 5;
		alterarPrimitivo(c);
		System.out.println(c);
	}

	// Criando a referencia no método.
// aqui recebe a referencia que tem em memória
	static void voltarDataParaValorPadrao(Data d) {
		d.dia = 1;
		d.mes = 1;
		d.ano = 1;
	}
//Aqui quando foi passado valor primitivo como método
	// é criado uma cópia e não muda nada do valor 
	static void alterarPrimitivo(int a) {
		a++;
	}
}
