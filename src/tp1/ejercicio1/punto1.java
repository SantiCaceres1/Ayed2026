package tp1.ejercicio1;

public class punto1 {
	
	public static void Confor (int numA, int numB) {
		System.out.println("CON FOR");
		for (int i = numA+1; i < numB; i++) {
			System.out.println("num:"+i);
		}
	}
	
	public static void Conwhile(int numA, int numB) {
		System.out.println("CON WHILE");
		int i=numA+1;
		while (i<numB) {
			System.out.println("num:"+i);
			i++;
		}
	}
	
	public static void Sinnada(int numA, int numB) {
		if(numA+1<numB) {
			System.out.println(numA+1);
			Sinnada(numA+1,numB);
		}
	}
	

	public static void main(String[] args) {
		int a=10;
		int b=20;
		Confor(a,b);
		Conwhile(a,b);
		System.out.println("-------------------");
		Sinnada(a,b);
	}
	

}
