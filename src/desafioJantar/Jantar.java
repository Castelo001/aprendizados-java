package desafioJantar;

public class Jantar {

	public static void main(String[] args) {
Comida c1 = new Comida("Lingiuca", 1.2);
Comida c2 = new Comida("Rapadura", 2.2);
	Pessoa p1 = new Pessoa("Adriano", 50.0);
	System.out.println(p1.apresentar());
	p1.comer(c2);
	p1.comer(c1);
	System.out.println(p1.apresentar());
	}

}
