package tp1.ejercicio3;

public class Test {
	public static void main(String[] args) {
		Estudiante e1 = new Estudiante("Pablo","Perez","2","pp@gmail.com","9y68");
		Estudiante e2 = new Estudiante("Patricio","Sanchez","5","ps@gmail.com","9y58");
		Profesor p1= new Profesor("Juan","Perez","8","Mate3","Informatica");
		Profesor p2=new Profesor("Patricio","Sanchez","5","Ayed","Informatica");
		Profesor p3=new Profesor("Patricio","Sanchez","5","Inge2","Informatica");
		Estudiante[] arreglo1= new Estudiante[2];
		Profesor[] arreglo2=new Profesor[3];
		arreglo1[0]=e1;
		arreglo1[1]=e2;
		arreglo2[0]=p1;
		arreglo2[1]=p2;
		arreglo2[2]=p3;
		for (Profesor profesor : arreglo2) {
			String info= profesor.tusDatos();
			System.out.println(info);
		}
		for (Estudiante estudiante : arreglo1) {
			String info=estudiante.tusDatos();
			System.out.println(info);
		}
	}
}
