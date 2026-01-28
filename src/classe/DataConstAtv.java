package classe;

public class DataConstAtv {

	int dia;
	int mes;
	int ano;

	DataConstAtv() {
		dia = 01;
		mes = 01;
		ano = 1970;
	}

	DataConstAtv(int diaPadrao, int mesPadrao, int anoPadrao) {
		dia = diaPadrao;
		mes = mesPadrao;
		ano = anoPadrao;

	}

	String dataFormatada() {
		return String.format("%02d/%02d/%d", dia, mes, ano);
	}

}
