package Encapsulacion;

public class Producto {
	
	private int codigo;
	private String nombre;
	private double precio;
	
	public Producto(int codigo, String nombre, double precio) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
	}
	
	// aplica un descuento al precio
	public void aplicarDescuento(double porcentaje) {
		double descuento = precio * porcentaje / 100;
		precio = precio - descuento;
	}
	
	public void mostrar() {
		System.out.println("Codigo: " + codigo);
		System.out.println("Nombre: " + nombre);
		System.out.println("Precio: Q" + precio);
	}
}