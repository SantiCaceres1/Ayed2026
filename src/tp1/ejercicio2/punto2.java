package tp1.ejercicio2;
import java.util.Scanner;
public class punto2 {
	
	public static int[] arreglo(int n) {
		int [] arreglo=new int[n];
		for (int i = 0; i < arreglo.length; i++) {
			arreglo[i]=n*(i+1);
		}
		return  arreglo;
	}
	
	public static void imprimir(int[] ar) {
		for (int i : ar) {
			System.out.println(i);
		}
	}
	
	public static void main(String[] args) {
		Scanner teclado= new Scanner(System.in);
		System.out.println("Ingrese un numero entero");
		int numero= teclado.nextInt();
		int[] ar= arreglo(numero);
		imprimir(ar);
	}
}
