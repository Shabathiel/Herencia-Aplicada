package aplicada;

import herencia.Animal;

public class Perro extends Animal{
	private String Raza;

	public Perro(String nombre, String raza) {
		super(nombre);
		Raza = raza;
	}
	
	@Override
	public void hacerSonido() {
		System.out.println("Guau");
	}
}
