package atividadeControle;

import java.util.Random;

public class AlexEstruturaRepAtv02 {

	public static void main(String[] args) {
		// Cria um objeto Random
		Random random = new Random();

        // Gera um número inteiro aleatório entre 1 e 10
        int numero = random.nextInt(10) + 1;

        // Exibe o número gerado
        System.out.println("Número gerado: " + numero);

        // Calcula e exibe a tabuada do número gerado
        System.out.println("Tabuada do " + numero + ":");
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
	}

}}
