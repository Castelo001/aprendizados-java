package controle;

public class WhileDeterminado {

	public static void main(String[] args) {
    int contador = 1;
    // while(exp <- true or false) SE FOR FALSE ELE REPETE ATÉ QUE MUDE
    while(contador <= 22) {
    	System.out.printf("i=%d\n",contador);
    	System.out.print("BomDia ");
    	contador +=1;  
    }
	}

}
