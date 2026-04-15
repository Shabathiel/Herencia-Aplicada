package aplicada;

public class Estudiante extends Persona{
	private String carnet;

	public Estudiante(String nombre, int edad, String carnet) {
		super(nombre, edad);
		this.carnet = carnet;
	}
	
	@Override
	public void mostrar() {
		System.out.println("Nombre: " + this.nombre);
		System.out.println("Edad: " + this.edad);
		System.out.println("Carnet: " + this.carnet + "\n");
	}
}
