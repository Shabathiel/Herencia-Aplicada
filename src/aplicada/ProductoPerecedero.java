package aplicada;

import java.time.LocalDate;

public class ProductoPerecedero extends Producto{
	private LocalDate expiracion;

	public ProductoPerecedero(String c, String n, int p, int s, LocalDate expiracion) {
		super(c, n, p, s);
		this.expiracion = expiracion;
	}
	
	public boolean estaVencido() {
		LocalDate today = LocalDate.now();
		
		if (today.isAfter(expiracion)){
			return true;
		}
		return false;
	}
}
