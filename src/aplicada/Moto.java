package aplicada;

public class Moto extends Vehiculo{
	
	private double cilindraje;

	public Moto(String marca, double velocidad, double cilindraje) {
		super(marca, velocidad);
		this.cilindraje = cilindraje;
	}
	
	@Override
	public void mostrarInfo() {
		System.out.println("Marca: " + this.marca);
		System.out.println("Velocidad: " + this.velocidad);
		System.out.println("Cilindraje: " + this.cilindraje);
	}
}
