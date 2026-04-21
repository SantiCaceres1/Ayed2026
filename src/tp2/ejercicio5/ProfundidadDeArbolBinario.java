package tp2.ejercicio5;

import tp1.ejercicio8.Queue;
import tp2.ejercicio1.BinaryTree;

public class ProfundidadDeArbolBinario {
	private BinaryTree<Integer> ab;
	
	public ProfundidadDeArbolBinario (BinaryTree<Integer>ab) {
		this.ab=ab;
	}
	
	public int  ProfundidadDeArbolBinario(int p) {
		if(ab==null ||ab.isEmpty()) {
			return 0;
		}
		int suma=0;
		Queue<BinaryTree<Integer>> cola= new Queue<BinaryTree<Integer>>();
		cola.enqueue(ab);
		cola.enqueue(null);
		int nivelActual=0;
		
		while (!cola.isEmpty() && nivelActual<=p) {
			BinaryTree<Integer> nodo= cola.dequeue();
			if(nodo!=null) {
				if(nivelActual==p) {
					suma+=nodo.getData();
				}
				if(nodo.hasLeftChild()) cola.enqueue(nodo.getLeftChild());
				if(nodo.hasRightChild()) cola.enqueue(nodo.getRightChild());
			}else {
				if(!cola.isEmpty()) {
					cola.enqueue(null);
					nivelActual++;
					if(nivelActual>p) break;
				}
			}
		}
		return suma;
	}
	
	public static void main(String[] args) {
		System.out.println("Test Profundiad solicirada");
        BinaryTree<Integer> ab = new BinaryTree<Integer>(4);
        ab.addLeftChild(new BinaryTree<Integer>(2));
        ab.addRightChild(new BinaryTree<Integer>(6));
        ab.getLeftChild().addLeftChild(new BinaryTree<Integer>(1));
        ab.getLeftChild().addRightChild(new BinaryTree<Integer>(3));
        ab.getRightChild().addLeftChild(new BinaryTree<Integer>(5));
        ab.getRightChild().addRightChild(new BinaryTree<Integer>(8));
        
        ProfundidadDeArbolBinario profu= new ProfundidadDeArbolBinario(ab);
        System.out.println(profu.ProfundidadDeArbolBinario(0));
	}

}
