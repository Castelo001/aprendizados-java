package classe;

public class DataTeste {

	public static void main(String[] args) {

		Data d1 = new Data();
		d1.dia = 15;
		d1.mes = 04;
		d1.ano = 1994;
		
		Data d2 = new Data();
	    d2.dia = 31;
	    d2.mes = 07;
	    d2.ano = 1964;
	
	    Data d3 = new Data();
	    
	    System.out.println(d3.dataFormatada());
	    System.out.println(d1.dataFormatada());
	    System.out.printf("%d/%d/%d\n", d2.dia,d2.mes,d2.ano);
	    d1.imprimirDataFormatada();
	
	System.out.println(d1.dataFormatada().length());
	}

}
