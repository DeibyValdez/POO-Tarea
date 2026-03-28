package Encapsulacion;

public class Calculadora {
	
	public double sumar(double a, double b) {
		return a + b;
	}
	
	public double restar(double a, double b) {
		return a - b;
	}
	
	public double multiplicar(double a, double b) {
		return a * b;
	}
	
	public double dividir(double a, double b) {
		// validar que no sea entre cero
		if (b == 0) {
			System.out.println("Error: no se puede dividir entre cero");
			return 0;
		}
		return a / b;
	}
}