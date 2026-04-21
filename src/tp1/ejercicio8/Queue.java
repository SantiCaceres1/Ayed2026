package tp1.ejercicio8;

import java.util.*;

public class Queue <T> extends Sequence{
	private List<T> data;
	
	public Queue() {
		this.data=new LinkedList<>();
	}
	
	public void enqueue(T dato) {
		this.data.addLast(dato);
	}
	
	public T dequeue() {
		T valor= this.data.getFirst();
		this.data.removeFirst();
		return valor;
	}
	
	public T head() {
		return this.data.getFirst();
	}

	@Override
	public int size() {
		return this.data.size();
	}

	@Override
	public boolean isEmpty() {
		return this.size() == 0;
	}

	@Override
	public String toString() {
		String aux="";
		for (T t : data) {
			aux+="dato:"+t;
		}
		return aux;
	}

	public List<T> getData() {
		return data;
	}
	

}
