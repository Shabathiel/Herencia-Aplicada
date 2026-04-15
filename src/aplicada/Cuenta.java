package aplicada;

public class Cuenta {
	protected String titular;
	protected int saldo;//La cuenta está en centavos
	
	public Cuenta(String t, int s) {
		this.titular = t;
		this.saldo = s*100;
	}
	
	public void depositar(int s) {
		System.out.println("Saldo actual: Q" + this.saldo/100);
		System.out.println("Monto a acreditar: Q" + s);
		this.saldo += s*100;
		System.out.println("Saldo final: Q" + this.saldo/100);
	}
	
	public void retirar(int s) {
		System.out.println("Saldo actual: Q" + this.saldo/100);
		System.out.println("Monto a acreditar: Q" + s);
		this.saldo -= s*100;
		System.out.println("Saldo final: Q" + this.saldo/100);
	}
	
	public void mostrar() {
		System.out.println("\nTitular: " + this.titular);
		System.out.println("Saldo: Q" + this.saldo/100);
	}
}
