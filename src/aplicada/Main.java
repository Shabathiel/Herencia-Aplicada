package aplicada;

import java.time.LocalDate;

public class Main {
	public static void main(String[] args) {
		ejercicio10();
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
	
	static void ejercicio3() {
		LocalDate first = LocalDate.parse("2026-05-25");
		LocalDate second = LocalDate.parse("2026-04-13");
		
		ProductoPerecedero p1 = new ProductoPerecedero("005","Manzana",500,20,first);
		ProductoPerecedero p2 = new ProductoPerecedero("006","Queso",1500,100,second);
		
		if (p1.estaVencido()) System.out.println("El producto está vencido");
		else System.out.println("El producto no está vencido");
		
		if (p2.estaVencido()) System.out.println("El producto está vencido");
		else System.out.println("El producto no está vencido");
	}
	static void ejercicio4() {
		Bus b1 = new Bus(30,"Ruta 1");
		b1.descripcion();
	}
	
	static void ejercicio5() {
		Gerente g1 = new Gerente("Jose",15000,800);
		
		System.out.println("Salario del gerente: Q" + g1.calcularSalario());
	}
	
	static void ejercicio6() {
		Perro a1 = new Perro("Algodon","Pastor aleman");
		
		a1.hacerSonido();
	}
	
	static void ejercicio7() {
		Moto m1 = new Moto("Yahoda", 180, 250);
		
		m1.mostrarInfo();
	}
	
	static void ejercicio8() {
		Rectangulo r1 = new Rectangulo("Rosa",20,10);
		Triangulo t1 = new Triangulo("Azul",20,10);
		
		System.out.println(r1.area());
		System.out.println(t1.area());
	}
	
	static void ejercicio9() {
		Libro l1 = new Libro("La llamada de Cthulhu", "H.P. Lovecraft");
		LibroDigital l2 = new LibroDigital("Metamorfosis","Franz Kafka",2.0);
		
		l1.mostrarInfo();
		l2.mostrarInfo();
	}
	
	static void ejercicio10() {
		Cliente cliente = new Cliente("Jose","2847");
		
		FacturaContado fc = new FacturaContado(cliente.getNit(),2500,8.5);
		System.out.println("Total con descuento: " + fc.calcularTotal());
		
		FacturaCredito fr = new FacturaCredito(cliente.getNit(),2500.0,10);
		System.out.print("Total con credito (10 cuotas): ");
		System.out.println(String.format("%.2f",fr.calcularTotal()));
	}
}
