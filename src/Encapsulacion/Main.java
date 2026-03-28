package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		
		// Ejercicio 1: Persona
		System.out.println("-----Ejercicio 1: Persona-----");
		
		Persona persona1 = new Persona("Carlos", "Lopez", 22);
		Persona persona2 = new Persona("Maria", "Gonzalez", 19);
		Persona persona3 = new Persona("Jose", "Perez", 35);
		
		persona1.mostrar();
		persona2.mostrar();
		persona3.mostrar();
		
		
		// Ejercicio 2: Rectangulo
		System.out.println("-----Ejercicio 2: Rectangulo-----");
		
		Rectangulo rect1 = new Rectangulo(5, 3);
		Rectangulo rect2 = new Rectangulo(8, 2);
		
		System.out.println("Rectangulo 1 -> Area: " + rect1.area() + " | Perimetro: " + rect1.perimetro());
		System.out.println("Rectangulo 2 -> Area: " + rect2.area() + " | Perimetro: " + rect2.perimetro());
		
		if (rect1.area() > rect2.area()) {
			System.out.println("El rectangulo 1 tiene mayor area");
		} else {
			System.out.println("El rectangulo 2 tiene mayor area");
		}
		System.out.println();
		
		
		// Ejercicio 3: Producto
		System.out.println("-----Ejercicio 3: Producto-----");
		
		Producto prod1 = new Producto(101, "Laptop", 5000);
		Producto prod2 = new Producto(102, "Audifonos", 350);
		
		System.out.println("-- Antes del descuento --");
		prod1.mostrar();
		prod2.mostrar();
		
		prod1.aplicarDescuento(10);
		prod2.aplicarDescuento(25);
		
		System.out.println("Despues del descuento");
		prod1.mostrar();
		prod2.mostrar();
		
		
		// Ejercicio 4: Cuenta
		System.out.println("-----Ejercicio 4: Cuenta-----");
		
		Cuenta cuenta1 = new Cuenta("Deiby Valdez", 1000);
		cuenta1.depositar(500);
		cuenta1.retirar(200);
		cuenta1.retirar(2000);
		cuenta1.depositar(100);
		System.out.println("----------");
		cuenta1.mostrarSaldo();
		System.out.println();
		
		
		// Ejercicio 5: Libro
		System.out.println("-----Ejercicio 5: Libro-----");
		
		Libro libro1 = new Libro("El Principito", "Antoine de Saint-Exupery", 96);
		Libro libro2 = new Libro("Don Quijote", "Miguel de Cervantes", 863);
		Libro libro3 = new Libro("Harry Potter", "J.K. Rowling", 309);
		
		libro1.mostrar();
		libro2.mostrar();
		libro3.mostrar();
		
		
		// Ejercicio 6: Calculadora
		System.out.println("-----Ejercicio 6: Calculadora-----");
		
		Calculadora calc = new Calculadora();
		double num1 = 12;
		double num2 = 4;
		
		System.out.println("Numeros: " + num1 + " y " + num2);
		System.out.println("Suma: " + calc.sumar(num1, num2));
		System.out.println("Resta: " + calc.restar(num1, num2));
		System.out.println("Multiplicacion: " + calc.multiplicar(num1, num2));
		System.out.println("Division: " + calc.dividir(num1, num2));
		System.out.println("Division entre 0: " + calc.dividir(num1, 0));
		System.out.println();
		
		
		// Ejercicio 7: Fecha
		System.out.println("-----Ejercicio 7: Fecha-----");
		
		Fecha fecha1 = new Fecha(15, 6, 2024);
		Fecha fecha2 = new Fecha(32, 13, 2023);
		Fecha fecha3 = new Fecha(1, 1, 2000);
		
		fecha1.mostrar();
		fecha2.mostrar();
		fecha3.mostrar();
	}
}