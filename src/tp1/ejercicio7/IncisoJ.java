package tp1.ejercicio7;

import java.util.*;

public class IncisoJ {
	private void unir(ArrayList<Integer>l1,ArrayList<Integer>l2,ArrayList<Integer>n,int pa,int pb) {
		if(pa==l1.size()&& pb==l2.size()) {
			return;
		}
		if(pa==l1.size()) {
			n.add(l2.get(pb));
			unir(l1,l2,n,pa,pb+1);
			return;
		}
		if(pb==l2.size()) {
			n.add(l1.get(pa));
			unir(l1,l2,n,pa+1,pb);
			return;
		}
		if(l1.get(pa)<=l2.get(pb)) {
			n.add(l1.get(pa));
			unir(l1,l2,n,pa+1,pb);
			return;
		}else {
			n.add(l2.get(pb));
			unir(l1,l2,n,pa,pb+1);
			return;
		}
	}
	public ArrayList<Integer> combinarOrdenado(ArrayList<Integer> lista1, ArrayList<Integer> lista2) {
	    // Si ambas son nulas o vacías, devolvemos la lista vacía "nueva"
	    if ((lista1 == null || lista1.isEmpty()) && (lista2 == null || lista2.isEmpty())) {
	        return new ArrayList<>(); 
	    }

	    // Si SOLO la lista 1 no sirve, el resultado es la lista 2
	    if (lista1 == null || lista1.isEmpty()) {
	        return new ArrayList<>(lista2); // Devolvemos una copia para no alterar la original
	    }

	    // Si SOLO la lista 2 no sirve, el resultado es la lista 1
	    if (lista2 == null || lista2.isEmpty()) {
	        return new ArrayList<>(lista1);
	    }

	    // Si llegamos acá, es SEGURO que ambas tienen datos
	    ArrayList<Integer> nueva = new ArrayList<>();
	    unir(lista1, lista2, nueva, 0, 0);
	    return nueva;
	}

}
