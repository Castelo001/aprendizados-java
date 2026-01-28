package classe;

public class AreaCircTest {
public static void main(String[] args) {
	AreaCirc a1 = new AreaCirc(5.6);
	//a1.pi=10;
	
	AreaCirc a2 = new AreaCirc(100);
	//a2.pi=5;
	
	// AreaCirc.PI = 3.1415; Aqui se não for final ainde modifica 
	// o atributo static
	 System.out.println(a1.area());
	 
	 System.out.println(AreaCirc.area(100));
	 //aqui o metodo area pertence a classe e é acessado direto da classe
	System.out.println(a2.area());
	System.out.println(AreaCirc.PI);
	System.out.println(Math.PI);
}
}
