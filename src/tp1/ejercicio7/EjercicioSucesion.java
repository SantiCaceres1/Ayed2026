package tp1.ejercicio7;

import java.util.*;

public class EjercicioSucesion {
	
	private void armar(List<Integer>l,int n) {
		l.add(n);
		if (n==1) {
			return ;
		}
		if(n%2==0) {
			armar(l,n/2);
		}else {
			armar(l,(3*n+1));
		}
		
	}
	public List<Integer> caclularSucesion(int n){
		List<Integer> listita=new LinkedList<Integer>();
		armar(listita,n);
		return listita;
	}
}
