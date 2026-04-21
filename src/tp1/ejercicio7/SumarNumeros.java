package tp1.ejercicio7;

import java.util.*;

public class SumarNumeros {
	private int suma(LinkedList<Integer> l,int indice) {
		if(indice==l.size()) {
			return 0;
		}		
		return l.get(indice) + suma(l,indice+1);
	}
	
	public int sumarLinkedList(LinkedList<Integer> lista) {
		if(lista!=null && lista.isEmpty()) {
			return 0;
		}
		return suma(lista,0);
	}


}
