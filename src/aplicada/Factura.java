package aplicada;

public class Factura {
	protected static int contadorID = 1;
	
	protected int numero;
	protected String cliente;
	protected double total;
	public Factura(String cliente, double total) {
		super();
		this.numero = contadorID++;
		this.cliente = cliente;
		if(total >= 0) this.total = total;
		else this.total = 0;
	}
	
	public double calcularTotal() {
		return this.total;
	}
}
