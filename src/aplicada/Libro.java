package aplicada;

public class Libro {
	protected String autor;
	protected String titulo;

	public Libro(String titulo, String autor) {
		super();
		this.autor = autor;
		this.titulo = titulo;
	}
	
	public void mostrarInfo() {
		System.out.println("Titulo: " + this.titulo);
		System.out.println("Autor: " + this.autor);
	}
}
