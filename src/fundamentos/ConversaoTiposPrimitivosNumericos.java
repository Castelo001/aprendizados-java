 package fundamentos;

public class ConversaoTiposPrimitivosNumericos {

	public static void main(String[] args) {
double a = 1;//conversão implicia
System.out.println(a);
float b =(float)1.123456788888;//fazendo um cast dizendo que está executando um float
System.out.println(b);
int c = 130; // numero máximo de byte que recebe int, +1 ele volta pro inicio -128
byte d = (byte)c;
System.out.println(d);
double e = 1.54645;
int f = (int) e;
System.out.println(f);
//conversão explicita
	}

}
