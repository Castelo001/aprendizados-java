 package classe;

public class ProdutoTeste {
	public static void main(String[] args) {

		Produto p1 = new Produto("Noteboock",4356.89);
		//p1.nome = "Noteboock";
		//p1.preco = 4356.89;
		//p1.desconto = 0.25;

		Produto p2 = new Produto("Caneta Preta2",12.56);
//		p2.nome = "Caneta Preta2";
//		p2.preco = 12.56;
//		Produto.desconto = 0.50; 
		
		System.out.println(p1.nome+" "+p1.precoComDesconto());
		System.out.println(p2.nome+" "+p2.precoComDesconto());
		//Aqui acessou direto da classe pra alterar o desconto
		// já que o desconto padrão é 25% nesse expemplo ele é determinado 50%
		//em toodos os produtos usados nesse produto.
      
		
		
		System.out.println(p1.nome);
		System.out.println(p2.nome);
   double valorFinal = p1.precoComDesconto();
   double valorFina2 = p2.precoComDesconto();
   double mediaCarrinho = (valorFinal + valorFina2)/2;
  
   System.out.printf("Média do carrinho = R$%.2f.",mediaCarrinho );
	}
}
