package classe;

public class Produto {
	//Dados
	String nome;
	double preco;
	double desconto = 0.25;
	//Quando é criado construtor manualmente igual está a baixo, 
	//o construtor padrao é perdido e agora tem que passar os parametros dentro
	// do objeto que for criado com o construtor(new) no produto Obejeto(ProdutoTeste)
	Produto(String nomeInicial,double precoInicial){
		 nome = nomeInicial;
	preco = precoInicial;
	}
	
double precoComDesconto() {
 return preco * (1-desconto);
 //Comportamento
 //APRENDER A SINTAXE DO MÉTODO
 // 
 
} }