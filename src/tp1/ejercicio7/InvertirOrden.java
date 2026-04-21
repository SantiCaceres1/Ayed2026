package tp1.ejercicio7;

import java.util.*;

public class InvertirOrden {
	private void Swap(int pI,int pF,List<Integer>l) {
		if(pI>=pF) {
			return;
		}
		int aux=l.get(pF);
		l.set(pF,l.get(pI));
		l.set(pI,aux);
		Swap(pI+1,pF-1,l);
	}
	
	public void invertirArrayList(ArrayList<Integer> lista) {
		if (lista != null && lista.size() > 1) {
	        Swap(0, lista.size() - 1, lista);
	    }
	}

}
