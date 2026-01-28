package classe;

public class Usuario {
	String nome;
	String email;

//AQUI VAI DAR DETERMINAR OS CRITERIOS PARA COMPARAÇÃO 
	// para jogar o
//pareido com o cast já estudado anteriormente.
	// if(objeto instanceof Usuario) {//"instanceof se o objeto
	public boolean equals(Object objeto) {
// se objeto for uma instancia de Usuario , se for verdadeiro implementa
		// a logica executa
		if (objeto instanceof Usuario) {
			Usuario outro = (Usuario) objeto; 
			// converte o obojeto de Object em um objeto de Usuario

			boolean nomeIgual = outro.nome.equals(this.nome);
			boolean emailIgual = outro.email.equals(this.email);

			return nomeIgual && emailIgual;
		} else {
			return false;
		}
	}
}
// for uma instancia do Usuario é veradeiro"
// return super.equals(objeto)
// Aqui ELE VERIFICA O NOME PEDRO SILVA E RETORNO O TAMANHO
// PODERIA RETORNAR QUALQUER OUTRA COISA. return 0;
