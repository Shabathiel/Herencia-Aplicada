package aplicada;

public class FacturaContado extends Factura{
	private double descuento;

	public FacturaContado(String cliente, double total, double descuento) {
		super(cliente, total);
		this.descuento = descuento;
	}
	
	@Override
	public double calcularTotal() {
		return this.total-this.descuento;
	}
}
