package operadores;

public class Unarios {

	public static void main(String[] args) {
   int a = 1 ;
   int b = 2;
   
   a++;//a = a + 1
   a--;//a = a - 1
		
   ++b; //b= b + 1;
   --b; //b= b - 1;
		
   System.out.println(a);
	System.out.println(b);
	
	System.out.println("Mini Desafio...");
	System.out.println(++a == b --);
	System.out.println(a == b);
	// da true pq o incremento antes ++a ele vai comparar antes do b --
	// precedencia, pq o incremento está antes da variável, ele compara com o b e só depois faz o decremento
	System.out.println(a);
	System.out.println(b);
	
	
	
	}

}
