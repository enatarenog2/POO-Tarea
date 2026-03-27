package Encapsulacion;

public class Rectangulo {

	private double base;
	private double altura;
	
	
	public Rectangulo(double base, double altura) {
		this.base = base;
		this.altura = altura;
	}
	
	public double area() {
		return base*altura;
	
	}
	
	public double perimetro() {
		return base*2+altura*2;
	
	}
}
