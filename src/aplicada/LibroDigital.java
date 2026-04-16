package aplicada;

public class LibroDigital extends Libro{
	protected double tamanio;

	public LibroDigital(String titulo, String autor, double tamanio) {
		super(titulo, autor);
		this.tamanio = tamanio;
	}
	
	@Override
	public void mostrarInfo() {
		System.out.println("Titulo: " + this.titulo);
		System.out.println("Autor: " + this.autor);
		System.out.println("Tamaño (MB): " + this.tamanio);
	}
}
