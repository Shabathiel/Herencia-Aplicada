package aplicada;

public class Vehiculo {
	protected String marca;
	protected double velocidad;
	
	public Vehiculo(String marca, double velocidad) {
		this.marca = marca;
		this.velocidad = velocidad;
	}
	
	public void mostrarInfo() {
		System.out.println("Marca: " + this.marca);
		System.out.println("Velocidad: " + this.velocidad);
	}
}
