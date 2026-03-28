package Encapsulacion;

public class Persona {
	
	// atributos de la persona
	private String nombre;
	private String apellido;
	private int edad;
	
	// constructor
	public Persona(String nombre, String apellido, int edad) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
	}
	
	// para mostrar los datos
	public void mostrar() {
		System.out.println("Nombre: " + nombre + " " + apellido);
		System.out.println("Edad: " + edad);
	}
}