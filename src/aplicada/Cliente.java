package aplicada;

public class Cliente {
	private String nombre;
	private String nit;
	public Cliente(String nombre, String nit) {
		this.nombre = nombre;
		this.nit = nit;
	}
	public String getNit() {
		return nit;
	}
	public void setNit(String nit) {
		this.nit = nit;
	}
	
	
}
