package tp1.ejercicio5;



public class Vector {
	private double max;
	private double min;
	private double promedio;
	private int [] vector;
	
	public Vector() {}
	
	public double getMax() {
		return max;
	}
	public void setMax(double max) {
		this.max = max;
	}
	public double getMin() {
		return min;
	}
	public void setMin(double min) {
		this.min = min;
	}
	public double getPromedio() {
		return promedio;
	}
	public void setPromedio(double promedio) {
		this.promedio = promedio;
	}
	
	public void setVector(int[] vector) {
		this.vector=vector;
	}
	public int[] getVector() {
		return vector;
	}

	@Override
	public String toString() {
		return "Vector [max=" + max + ", min=" + min + ", promedio=" + promedio + "]";
	}
	
	
	

}
