package fundamentos;

public class Temperatura {

	public static void main(String[] args) {
		final double restDiv = 5.0 / 9.0;
		final double reduzConst = -32;
		double F = 100;
		double C = (F + reduzConst) * restDiv;
		System.out.println("é equivalente a" + C + "º" + "Celcius");

	}

}
