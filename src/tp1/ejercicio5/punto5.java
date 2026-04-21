package tp1.ejercicio5;

public class punto5 {
	private static Vector resultado;
	
	public static void setearValores() {
		resultado.setMax(calcularMaximo(resultado.getVector()));
		resultado.setMin(calcularMinimo(resultado.getVector()));
		resultado.setPromedio(calcularPromedio(resultado.getVector()));
	}

	private  static double calcularMaximo(int[] arreglo) {
		double max=-1;
		for (int i : arreglo) {
			if(i>max) {
				max=i;
			}
		}
		return max;
	}
	private static double calcularMinimo(int [] arreglo) {
		double min=999999;
			for (int i : arreglo) {
				if(i<min) {
					min=i;
				}
			}
		return min;
	}
	private static double calcularPromedio(int [] arreglo) {
		double prom=0.0;
		int tam=arreglo.length;
		for (int i : arreglo) {
			prom+=i;
		}
		prom=prom/tam;
		return prom;
	}
	public static double[] devolverValor(int[] arreglo) {
		double [] valores= new double [3];
		valores[0]=calcularMaximo(arreglo);
		valores[1]=calcularMinimo(arreglo);
		valores[2]=calcularPromedio(arreglo);
		return valores;
	}
	
	public static Vector cargarObjeto(Vector v) {
		v.setMax(calcularMaximo(v.getVector()));
		v.setMin(calcularMinimo(v.getVector()));
		v.setPromedio(calcularPromedio(v.getVector()));
		return v;
	}
	
	
	public static void main(String[] args) {
		double [] valores= new double [3];
		int [] arreglo= new int[5];
		arreglo[0]=1;
		arreglo[1]=2;
		arreglo[2]=3;
		arreglo[3]=4;
		arreglo[4]=5;
		
		System.out.println("PUNTO A");
		valores=devolverValor(arreglo);
		for (double i : valores) {
			System.out.println(i);
		}
		System.out.println("PUNTO B");
		Vector v1= new Vector();
		v1.setVector(arreglo);
		cargarObjeto(v1);
		System.out.println(v1.toString());
		System.out.println("PUNTO C");
		resultado=new Vector();
		resultado.setVector(arreglo);
		setearValores();
		System.out.println(resultado.toString());
	}
	

}

