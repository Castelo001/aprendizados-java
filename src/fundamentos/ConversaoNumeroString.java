package fundamentos;

public class ConversaoNumeroString {

	public static void main(String[] args) {
  Integer num1 = 10000;
  System.out.println(num1.toString().length());
	//Transforma 
	int num2 = 100000;
	System.out.println(Integer.toString(num2).length());
	System.out.println((""+num2).length());// dessa forma declara um string vazia
	System.out.println((""+num1).length());//automaticamente o java converte p String
	
	Integer numeral = 700;
	
	System.out.println(numeral.toString().length());
	System.out.println(numeral);
	int numPrim = 24;
	
	System.out.println(Integer.toString(numPrim).length());
	
	
	
	
	}
}
