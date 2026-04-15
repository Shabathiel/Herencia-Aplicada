package aplicada;

public class Main {
	public static void main(String[] args) {
		ejercicio2();
	}
	
	static void ejercicio1() {
		Docente d1 = new Docente("Jose",34,"Maistro");
		Estudiante e1 = new Estudiante("Miguel",20,"0905");
		
		d1.mostrar();
		e1.mostrar();
	}
	
	static void ejercicio2() {
		CuentaCorriente c1 = new CuentaCorriente("Jose",200,-100);
		
		c1.retirar(250);
		
		c1.retirar(150);
		
		c1.retirar(100);
	}
}
