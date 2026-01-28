package classe;

// crie um metodo obeterData(..) e o metodo retorna um tipo, defina
// o tipo de retorno, se tem parametros ou não e em dataTeste refatore. 

public class Data {
	int dia = 01;
	int mes = 01;
	int ano =1970 ;
//data zero o calendariu iunix
	 Data(int diaC,int mesC, int anoC){
		 dia = diaC;
		 mes = mesC;
		 ano = anoC;
	 }
	 Data(){
		 
	 }
	
	String dataFormatada() {

		return String.format("%d/%d/%d", dia, mes, ano);
	}

	void imprimirDataFormatada() {
		System.out.println(dataFormatada());
	}
}
					 