package tp2.ejercicio6;

import tp2.ejercicio1.BinaryTree;

public class Transformacion {
	private BinaryTree<Integer> ab;
	 
	private int recorrido(BinaryTree<Integer>ab){
		int hd=0;int hi=0;
		
		if(ab.hasLeftChild()) {
			hi=recorrido(ab.getLeftChild());
		}
		if(ab.hasRightChild()) {
			hd=recorrido(ab.getRightChild());
		}
		int valorViejo=ab.getData();
		ab.setData(hi+hd);
		
		return valorViejo+hi+hd;
	}
	
	
	public BinaryTree<Integer> suma(){
		BinaryTree<Integer>nuevo=new BinaryTree<Integer>();
		if(ab==null|| ab.isEmpty()) {
			return null;
		}
		recorrido(ab);
		return ab;
	}
}
