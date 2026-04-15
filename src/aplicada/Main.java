package aplicada;

public class Main {
	public static void main(String[] args) {
		ejercicio1();
	}
	
	static void ejercicio1() {
		Docente d1 = new Docente("Jose",34,"Maistro");
		Estudiante e1 = new Estudiante("Miguel",20,"0905");
		
		d1.mostrar();
		e1.mostrar();
	}
}
