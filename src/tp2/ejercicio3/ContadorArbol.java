package tp2.ejercicio3;

import java.util.*;

import tp2.ejercicio1.BinaryTree;

public class ContadorArbol {
	   private BinaryTree<Integer> arbol;
	   
	   private boolean esPar(int n) {
		   return n%2==0;
	   }
	   
	   private void inOrden(List<Integer>l,BinaryTree<Integer>ab) {
		   if(ab.hasLeftChild()) {
			   inOrden(l,ab.getLeftChild());
		   }
		   if(esPar(ab.getData())) {
			   l.add(ab.getData());
		   }
		   if(ab.hasRightChild()) {
			   inOrden(l,ab.getRightChild());
		   }
	   }
	   
	   private void postOrden(List<Integer>l,BinaryTree<Integer>ab) {
		   if(ab.hasLeftChild()) {
			   postOrden(l,ab.getLeftChild());
		   }
		   if(ab.hasRightChild()) {
			   postOrden(l,ab.getRightChild());
		   }
		   if(esPar(ab.getData())) {
			   l.add(ab.getData());
		   }
	   }
	   
	   public List<Integer> numerosPares(){
		   List<Integer>l=new LinkedList<Integer>();
		   if (this.arbol.isEmpty()) {
			   return null;
		   }else {
			   inOrden(l,this.arbol);
			   postOrden(l,this.arbol);
		   }
		   return l;
	   }
	   
	   
}
