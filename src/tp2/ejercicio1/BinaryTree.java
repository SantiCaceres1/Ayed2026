package tp2.ejercicio1;

import java.util.List;

import tp1.ejercicio8.Queue;

public class BinaryTree<T> {

	private T data;
	private BinaryTree<T> leftChild;
	private BinaryTree<T> rightChild;

	public BinaryTree() {
		super();
	}

	public BinaryTree(T data) {
		this.data = data;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	/**
	 * Preguntar antes de invocar si hasLeftChild()
	 * 
	 * @return
	 */
	public BinaryTree<T> getLeftChild() {
		return leftChild;
	}

	/**
	 * Preguntar antes de invocar si hasRightChild()
	 * 
	 * @return
	 */
	public BinaryTree<T> getRightChild() {
		return this.rightChild;
	}

	public void addLeftChild(BinaryTree<T> child) {
		this.leftChild = child;
	}

	public void addRightChild(BinaryTree<T> child) {
		this.rightChild = child;
	}

	public void removeLeftChild() {
		this.leftChild = null;
	}

	public void removeRightChild() {
		this.rightChild = null;
	}

	public boolean isEmpty() {
		return (this.isLeaf() && this.getData() == null);
	}

	public boolean isLeaf() {
		return (!this.hasLeftChild() && !this.hasRightChild());

	}

	public boolean hasLeftChild() {
		return this.leftChild != null;
	}

	public boolean hasRightChild() {
		return this.rightChild != null;
	}

	@Override
	public String toString() {
		return this.getData().toString();
	}

	public int contarHojas() {
		if (this.isLeaf()) {
			return 1;
		} else {
			int i = 0;
			if (this.hasLeftChild()) {
				i += this.getLeftChild().contarHojas();
			}
			if (this.hasRightChild()) {
				i+= this.getRightChild().contarHojas();
			}
			return i;
		}
		
	}

	private void recorridoEspejo(BinaryTree<T> original,BinaryTree<T>espejo) {
		if(original.hasLeftChild()) {
			BinaryTree <T> aux = new BinaryTree<> (original.getLeftChild().getData());
			espejo.addRightChild(aux);
			recorridoEspejo(original.getLeftChild(),espejo.getRightChild());
		}
		if(original.hasRightChild()) {
			BinaryTree <T> aux = new BinaryTree<> (original.getRightChild().getData());
			espejo.addLeftChild(aux);
			recorridoEspejo(original.getRightChild(),espejo.getLeftChild());
		}
	}
	public BinaryTree<T> espejo() {
		if(this.isEmpty()) {//siempre chequear que no este vacio o no sea null
			return null;
		}
		BinaryTree<T> tEspejo = new BinaryTree<>(this.getData());
		recorridoEspejo(this,tEspejo);
		return tEspejo;
	}

	// 0<=n<=m
	public void entreNiveles(int n, int m) {
		if (this.isEmpty() || n > m) return;

		Queue<BinaryTree<T>> cola = new Queue<BinaryTree<T>>();
		cola.enqueue(this);
		cola.enqueue(null); // marcador de nivel
		int nivelActual = 0;

		while (!cola.isEmpty() && nivelActual <= m) {
			BinaryTree<T> nodo = cola.dequeue();

			if (nodo != null) {
				if (nivelActual >= n && nivelActual <= m) {
					System.out.print(nodo.getData() + " ");
				}
				if (nodo.hasLeftChild()) cola.enqueue(nodo.getLeftChild());
				if (nodo.hasRightChild()) cola.enqueue(nodo.getRightChild());
			} else {
				// cambio de nivel
				if (!cola.isEmpty()) {
					cola.enqueue(null);
					nivelActual++;
					if (nivelActual > m) break; // ya no hay que imprimir más
					System.out.println(); // salto de línea entre niveles
				}
			}
		}
	}

	
	public String toString1() {
	    StringBuilder sb = new StringBuilder();
	    printTree(this, sb, "", true);
	    return sb.toString();
	}
	
	public void printTree(BinaryTree<T> node, StringBuilder sb, String prefix, boolean isLeft) {
		if (node != null) {
	        sb.append(prefix);
	        sb.append(isLeft ? "@ " : "#");
	        sb.append(node.getData() != null ? node.getData().toString() : "null");
	        sb.append("\n");
	        if (node.hasLeftChild() || node.hasRightChild()) {
	        	printTree(node.getLeftChild(), sb, prefix + (isLeft ? "│   " : "    "), true);
	        	printTree(node.getRightChild(), sb, prefix + (isLeft ? "│   " : "    "), false);
	        }
	    }
	}
	
	public void printPreOrden() {
		System.out.println(this.getData());
		if(this.hasLeftChild()) {
			this.getLeftChild().printPreOrden();
		}
		if(this.hasRightChild()) {
			this.getRightChild().printPreOrden();
		}
	}
	
		
	
	public void printInOrden() {
		if(this.hasLeftChild()) {
			this.getLeftChild().printInOrden();
		}
		System.out.println(this.getData());
		if(this.hasRightChild()) {
			this.getRightChild().printInOrden();
		}
	}
	
	public void printPostOrden() {
		if(this.hasLeftChild()) {
			this.getLeftChild().printPostOrden();
		}
		if(this.hasRightChild()) {
			this.getRightChild().printPostOrden();
		}
		System.out.println(this.getData());
	}
	
	public void printLevelTraversal() {
		BinaryTree<T> ab=null;		
		Queue<BinaryTree<T>> cola= new Queue<BinaryTree<T>>();
		cola.enqueue(this);
		cola.enqueue(null);
		while(!cola.isEmpty()) {
			ab=cola.dequeue();
			if(ab!=null) {
				System.out.println(ab.getData());
				if(ab.hasLeftChild()) {
					cola.enqueue(ab.getLeftChild());
				}
				if(ab.hasRightChild()) {
					cola.enqueue(ab.getRightChild());
				}
			}else if(!cola.isEmpty())  {
				System.out.println();
				cola.enqueue(null);
			}
		}
		
	}
	
	public void recorrerInOrdenYFiltrarPares(List<T> resultado) {
	    if (this.hasLeftChild()) {
	        this.getLeftChild().recorrerInOrdenYFiltrarPares(resultado);
	    }

	    if ((int)this.getData() % 2 == 0) {
	        resultado.add(this.getData());
	    }

	    if (this.hasRightChild()) {
	        this.getRightChild().recorrerInOrdenYFiltrarPares(resultado);
	    }
	}
	public void recorrerPostOrdenYFiltrarPares(List<T> resultado) {
	    if (this.hasLeftChild()) {
	        this.getLeftChild().recorrerInOrdenYFiltrarPares(resultado);
	    }

	    if (this.hasRightChild()) {
	        this.getRightChild().recorrerInOrdenYFiltrarPares(resultado);
	    }
	    if ((int)this.getData() % 2 == 0) {
	        resultado.add(this.getData());
	    }
	}
		
}

