package tp2.ejercicio7;

import tp2.ejercicio1.BinaryTree;

public class ParcialArboles {
	private BinaryTree<Integer>ab;
	
	private int contarHijos(BinaryTree<Integer>ab) {
		int hi=0; int hd=0;
		if(ab.isLeaf()||ab==null) {
			return 0;
		}
		if(ab.hasLeftChild()&&!ab.hasRightChild()) {
			hi+=
		}
	}
	
	private int recorrido(int n) {
		
	}
	
	public boolean isLeaftTree(int num) {
		boolean ok=false;
		if(ab==null||ab.isEmpty()) {
			return ok;
		}
		
		return ok;
	}
	
	
}


/*	
	private int recorrido(BinaryTree<Integer>ab) {
		int hi=0;int hd=0;
		if(ab.hasLeftChild()) {
			hi+=recorrido(ab.getLeftChild());
		}
		if(ab.hasRightChild()) {
			hd+=recorrido(ab.getRightChild());
		}
		if(!ab.hasLeftChild()) {
			hi=-1;
		}
		if(!ab.hasRightChild()) {
			hd=-1;
		}
		
		if(hi>hd) {
			return 1;
		}		
		return 0;
	}
	
	private boolean busqueda(int num,BinaryTree<Integer>ab) {
		boolean exito=false;
		if(ab.getData()==num) {
			if(recorrido(ab)>0) {
				return true;
			}
			return false;
		}
		if(ab.hasLeftChild()) {
			exito=busqueda(num,ab.getLeftChild());
		}
		if(ab.hasRightChild()) {
			exito=busqueda(num,ab.getRightChild());
		}
		return exito;
	}
	
	
	public boolean isLeftTree(int num) {
		if(ab!=null||!ab.isEmpty()) {
			return busqueda(num,ab);
		}else {
			return false;
		}
	}
 */