package aplicada;

public class FacturaCredito extends Factura{
	private double recargo;
	private int cuotas;
	
	public FacturaCredito(String cliente, double total, int c) {
		super(cliente, total);
		this.cuotas = c;
		this.recargo = (this.total / c);
		
	}
	
	@Override
	public double calcularTotal() {
		return (this.recargo * this.cuotas) * 1.05;
	}
	
}
