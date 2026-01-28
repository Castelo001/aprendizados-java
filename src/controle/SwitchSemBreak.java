package controle;

public class SwitchSemBreak {

	public static void main(String[] args) {
// Muito Raro isso acontecer.
// Switch geralmente é usado com Break
	//if(bool)...
		//while(bol)...
		//for(;bool;)...
		// Switch recebe diretamente um valor.
		//Explicando a lógica do Switch; ele executa o primeiro bloco
		// executa o primeiro case  e chama todos os outros.
		String faixa = "a";	
	    switch(faixa.toLowerCase()) {
	    case "preta":
	    	System.out.println("Sei o Bassai-Dai..");
	    case "marrom":
	    	System.out.println("Sei o Tekki Shodan..");
	    case "roxa":
	    	System.out.println("Sei o Heian Godan..");
	    case "verde":
	    	System.out.println("Sei o Heian Sandan..");
	    case "laranja":
	    	System.out.println("Sei o Heian Nidan..");
	    case "amarela":
	    	System.out.println("Sei o Heian Shodan..");
	    case "vermelha":
	    	System.out.println("Sei o Bassai-Dai..");
	    break;
	    default:
	    	System.out.println("Não sei de nada");
	    }
	
	
	
	
	}

}
