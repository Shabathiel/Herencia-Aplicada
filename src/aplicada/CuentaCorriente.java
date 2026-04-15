package aplicada;

public class CuentaCorriente extends Cuenta{
	private int limite;

	public CuentaCorriente(String t, int s, int limite) {
		super(t, s);
		this.limite = limite*100;
	}
	
	@Override
	public void retirar(int s) {
		if (this.saldo < this.limite) {
			System.out.println("Saldo exedido del limite, cancelando transacción");
			return;
		}
		
		System.out.println("Saldo actual: Q" + this.saldo/100);
		System.out.println("Monto a acreditar: Q" + s);
		this.saldo -= s*100;
		System.out.println("Saldo final: Q" + this.saldo/100);
	}
}
