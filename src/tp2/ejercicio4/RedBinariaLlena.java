package tp2.ejercicio4;

import tp2.ejercicio1.BinaryTree;

public class RedBinariaLlena{
	private BinaryTree<Integer> ab;
	
	public RedBinariaLlena(BinaryTree<Integer>n) {
		this.ab=new BinaryTree<Integer>();
		this.ab=n;
		
	}
	
	private int recorrer(BinaryTree<Integer>ab) {
		//posOrden
		int hi=0;int hd=0; int max=0;
		if(ab.isLeaf()) {
			return ab.getData();			
		}
		if(ab.hasLeftChild()) {
			hi=recorrer(ab.getLeftChild());
		}
		if(ab.hasRightChild()) {
			hd=recorrer(ab.getRightChild());
		}
		
		max+=Math.max(hi, hd);
		max+=ab.getData();
		return max;
		
	}
	
	public  int retardoReenvio() {
		if(this.ab==null || this.ab.isEmpty()) {
			return 0;
		}		
		return recorrer(this.ab);
	}
	public static void main(String[] args) {
		System.out.println("Test mayor retardo");
        BinaryTree<Integer> ab = new BinaryTree<Integer>(4);
        ab.addLeftChild(new BinaryTree<Integer>(2));
        ab.addRightChild(new BinaryTree<Integer>(6));
        ab.getLeftChild().addLeftChild(new BinaryTree<Integer>(1));
        ab.getLeftChild().addRightChild(new BinaryTree<Integer>(3));
        ab.getRightChild().addLeftChild(new BinaryTree<Integer>(5));
        ab.getRightChild().addRightChild(new BinaryTree<Integer>(8));
        
        RedBinariaLlena red = new RedBinariaLlena(ab);
        System.out.println("El mayor retardo posible es de: " + red.retardoReenvio() + " segundos");
	}
}
