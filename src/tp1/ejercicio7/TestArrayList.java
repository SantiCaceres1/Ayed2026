package tp1.ejercicio7;

import java.util.*;
import tp1.ejercicio3.*;

public class TestArrayList {
	
	private static boolean recorrer(ArrayList<Integer>l) {
		int pa=0;
		int pu=l.size()-1;
		boolean result=true;
		while ((pa<pu) && (result)) {
				if(l.get(pa).equals(l.get(pu))) {
					pa++;
					pu--;
				}else {
					result =false;
				}
			}
		return result;
	}
	
	public static boolean esCapicua(ArrayList<Integer> lista) {
		return recorrer(lista);
	}
	
	private static boolean existe(Estudiante e, List<Estudiante> l) {
		boolean existe=false;
		for (Estudiante estudiante : l) {
			if (estudiante.equals(e)) {
				existe=true;
			}
		}
		return existe;
	}
	
	private static void agregar(List<Estudiante> l) {
		Estudiante e4= new Estudiante("Pepe","Reina","AYED","PEPE@gmail.com","3y7");
		if(existe(e4,l)) {
			System.out.println("El estudiante "+ e4.getNombre()+ " ya existe en la lista, no se puede agregar");
		}else {
			l.add(e4);
		}
	}
	
	public static void crearLista() {
		Estudiante e1= new Estudiante("Santiago","Caceres","algebra","santi@gmail.com","6y7");
		Estudiante e2= new Estudiante("Manuel","Erron","mate2","manu@gmail.com","6y90");
		Estudiante e3= new Estudiante("Mariano","Gomez","mate1","marian@gmail.com","68y7");
		List <Estudiante> l1;
		l1=new LinkedList<Estudiante>();
		l1.add(e1);
		l1.add(e2);
		l1.add(e3);
		List<Estudiante>copia=new LinkedList<Estudiante>(l1);
		System.out.println("Imprimir:");
		System.out.println("Lista uno");
		for (Estudiante estudiante : l1) {
			System.out.println(estudiante.tusDatos());
		}
		System.out.println("........");
		System.out.println("copia");
		for (Estudiante estudiante : copia) {
			System.out.println(estudiante.tusDatos());
		}
		l1.getFirst().setApellido("MACARRON");
		System.out.println("Luego del cambio--------------------");
		System.out.println("Imprimir:");
		System.out.println("Lista uno");
		for (Estudiante estudiante : l1) {
			System.out.println(estudiante.tusDatos());
		}
		System.out.println("........");
		System.out.println("copia");
		for (Estudiante estudiante : copia) {
			System.out.println(estudiante.tusDatos());
		}
		agregar(l1);
		System.out.println("agregamos nuevo estudiante");
		for (Estudiante estudiante : l1) {
			System.out.println(estudiante.tusDatos());
		}
		System.out.println("CAPICUAAA--------------");
		ArrayList<Integer> capicua = new ArrayList<Integer>();
		//capicua.add(4);
		capicua.add(2);
		capicua.add(0);
		capicua.add(0);
		capicua.add(2);
		System.out.println(esCapicua(capicua));
		
	}
	
	public static void main(String[] args) {
		ArrayList<Integer> lista1 = new ArrayList<Integer>();
		lista1.add(10);
		lista1.add(30);
		lista1.add(40);
		lista1.add(100);
		lista1.add(1090);
		lista1.add(1);
		for (Integer integer : lista1) {
			System.out.println("-----");
			System.out.println("|"+integer+"|");
			System.out.println("-----");
		}
		
		System.out.println(".....................................");
		
		LinkedList<Integer> lista2 = new LinkedList<Integer>();
		lista2.add(10);
		lista2.add(30);
		lista2.add(40);
		lista2.add(100);
		lista2.add(1090);
		lista2.add(1);
		for (Integer integer : lista2) {
			System.out.println("-----");
			System.out.println("|"+integer+"|");
			System.out.println("-----");
		}
		
		System.out.println("Crear lista");
		crearLista();
	}

}

/*
 Al ser 2 listas distintas, pero el elemento apunta a una misma direccion osea que si se cambia de uno, se cambia del otro
 Existen 3 formas de copiar una lista 
 la primera al hacer l1=copia -> que solo copia la referencia de la lista.
 la segunda  al hacer list<T> copia = new LinkedList<T>(l1); y son cajitas diferentes, pero el contenido es el mismo
 la tercera agarras con en la 2da, pero en vez de poner la lista qeu vas a copiar adentro del parentiesis copias elemento por elemento
 
 */
