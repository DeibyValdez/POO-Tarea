package Encapsulacion;

public class Rectangulo {
	
	private double base;
	private double altura;
	
	public Rectangulo(double base, double altura) {
		this.base = base;
		this.altura = altura;
	}
	
	// calcula el area
	public double area() {
		return base * altura;
	}
	
	// calcula el perimetro
	public double perimetro() {
		return 2 * (base + altura);
	}
}