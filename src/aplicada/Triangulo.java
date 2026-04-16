package aplicada;

public class Triangulo extends Figura{

	public Triangulo(String color, double base, double altura) {
		super(color, base, altura);
	}
	
	@Override
	public double area(){
		return (this.getAltura() * this.getBase())/2;
	}
	
}
