package fundamentos;

public class DesafioAritimético {

	public static void main(String[] args) {
 
		double numA = Math.pow(6*(3+2),2);
		double denA = 3*2;
		
		double numB = (1-5)*(2-7);
		double denB = 2;
		
		double superiorA = numA/denA;
		
		double superiorB = Math.pow(numB/denB,2);
		
		double superior = Math.pow((superiorA-superiorB),3);
		
		double inferior = Math.pow(10,3);
		
		double resultado = superior/inferior;
		
        System.out.println(resultado);		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		//int a = 2+3 -10;
 //int b = (int)Math.pow(a,3);
//Math eleva a potencia power
 /*double numA = ((1-5)*(2-7))/2;
 double ResA = Math.pow(numA, 2);
 System.out.println(ResA);
 double numB = (6*(3+2));
		 double ResB = Math.pow(numB,2);
		 double FinB = ResB/6;
		 System.out.println(FinB);
		 double Final = (FinB - ResA);
		 double Res1F = Final+Math.pow(Final, 3);
		  double Pot = Res1F / Math.pow(10,3);
System.out.println(Pot); 
System.out.println(b);
*/
	}

}
